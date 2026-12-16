package eventmanager;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Proposal, account, category, and policy rules owned by the Event Manager. */
public final class EventManagerService extends SharedDataService {
    public EventManagerService(SharedDataService shared) {
        super(shared);
    }

    // A manager must keep their own manager access to avoid locking out the system.
    public void account(String id, String name, String email, Role newRole, String roleId,
            boolean active) throws IOException {
        role(Role.EVENT_MANAGER);
        Record user = get("user", id);
        if (user.id().equals(current().id()) && (!active || newRole != Role.EVENT_MANAGER)) {
            throw new IllegalArgumentException("Cannot remove your own manager access");
        }
        name = required(name, "Name");
        email = required(email, "Email").toLowerCase(Locale.ROOT);
        if (!email.equalsIgnoreCase(user.get("email")) && !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Enter a valid email address");
        }

        roleId = roleId.trim().toUpperCase(Locale.ROOT);
        if (roleId.isEmpty()) {
            roleId = nextRoleId(newRole);
        } else if (!roleId.equalsIgnoreCase(user.get("roleId")) || !newRole.name().equals(user.get("role"))) {
            roleId = formatRoleId(newRole, roleId);
        }
        for (Record other : all("user")) {
            if (other.id().equals(id)) continue;
            if (other.get("email").equalsIgnoreCase(email)) {
                throw new IllegalArgumentException("Email already exists");
            }
            if (other.get("roleId").equalsIgnoreCase(roleId)) {
                throw new IllegalArgumentException("Role ID already exists");
            }
        }

        Map<String, String> oldFields = user.fields();
        user.set("name", name).set("email", email).set("role", newRole)
                .set("roleId", roleId).set("active", active);
        try {
            save();
        } catch (IOException e) {
            for (String field : oldFields.keySet()) {
                user.set(field, oldFields.get(field));
            }
            throw e;
        }
    }

    private String formatRoleId(Role role, String roleId) {
        if (!roleId.matches(role.prefix() + "[0-9]{1,9}")) {
            throw new IllegalArgumentException("Use a role ID like " + role.prefix() + "01");
        }
        int number = Integer.parseInt(roleId.substring(role.prefix().length()));
        if (number == 0) {
            throw new IllegalArgumentException("Role ID number must be greater than zero");
        }
        return role.prefix() + String.format(Locale.ROOT, "%02d", number);
    }

    public void category(String name) throws IOException {
        role(Role.EVENT_MANAGER);
        name = required(name, "Category");
        for (Record row : all("category")) {
            if (row.get("name").equalsIgnoreCase(name)) {
                throw new IllegalArgumentException("Category already exists");
            }
        }
        store.add(store.newCategory(name).set("name", name).set("active", true));
        save();
    }

    // A policy controls both event capacity and the withdrawal refund cutoff.
    public void policy(String name, String cap, String hours) throws IOException {
        role(Role.EVENT_MANAGER);
        Record policy = store.newRecord("policy").set("name", required(name, "Policy"))
                .set("capacity", positive(cap, "Capacity"))
                .set("refundHours", nonnegative(hours, "Refund hours"));
        store.add(policy);
        save();
    }

    public void reviewEvent(String id, boolean approve, String remarks)
            throws IOException {
        role(Role.EVENT_MANAGER);
        Record event = event(id);
        if (!event.get("status").equals("submitted")) {
            throw new IllegalStateException("Only submitted events can be reviewed");
        }
        if (approve) {
            event.set("status", "approved");
        } else {
            releaseVenue(event);
            event.set("status", "rejected");
        }
        event.set("remarks", remarks);
        save();
    }

    // A rejected or cancelled event no longer reserves its venue.
    private void releaseVenue(Record event) {
        event.set("venue", "");
        for (Record request : all("request")) {
            if (request.get("event").equals(event.id())
                    && request.get("status").equals("approved")) {
                request.set("status", "rejected").set("reason", "Event rejected");
            }
        }
    }

    public void cancelEvent(String id, String reason) throws IOException {
        role(Role.EVENT_MANAGER);
        Record event = event(id);
        if (List.of("cancelled", "completed").contains(event.get("status"))) {
            throw new IllegalStateException("Event already ended");
        }
        event.set("status", "cancelled").set("remarks", required(reason, "Reason"));
        releaseVenue(event);
        // Finance will process each verified payment as a separate refund request.
        for (Record registration : all("registration")) {
            if (registration.get("event").equals(id)
                    && registration.get("payment").equals("verified")) {
                store.add(store.newRecord("refund").set("registration", registration.id())
                        .set("amount", event.get("fee")).set("status", "pending")
                        .set("reason", "Event cancelled"));
                registration.set("payment", "refund_pending");
            }
        }
        save();
    }
}
