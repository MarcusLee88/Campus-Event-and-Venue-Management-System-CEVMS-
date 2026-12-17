package eventmanager;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.util.Locale;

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

        Record backup = new Record("user", id);
        backup.copyFieldsFrom(user);
        user.set("name", name);
        user.set("email", email);
        user.set("role", newRole);
        user.set("roleId", roleId);
        user.set("active", active);
        try {
            save();
        } catch (IOException e) {
            user.copyFieldsFrom(backup);
            throw e;
        }
    }

    private String formatRoleId(Role role, String roleId) {
        if (!roleId.startsWith(role.prefix()) || roleId.length() > role.prefix().length() + 9
                || !shared.TextStore.isDigits(roleId.substring(role.prefix().length()))) {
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
        Record newCategory = store.newCategory(name);
        newCategory.set("name", name);
        newCategory.set("active", true);
        store.add(newCategory);
        save();
    }

    // A policy controls both event capacity and the withdrawal refund cutoff.
    public void policy(String name, String cap, String hours) throws IOException {
        role(Role.EVENT_MANAGER);
        Record policy = store.newRecord("policy");
        policy.set("name", required(name, "Policy"));
        policy.set("capacity", positive(cap, "Capacity"));
        policy.set("refundHours", nonnegative(hours, "Refund hours"));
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
                request.set("status", "rejected");
                request.set("reason", "Event rejected");
            }
        }
    }

    public void cancelEvent(String id, String reason) throws IOException {
        role(Role.EVENT_MANAGER);
        Record event = event(id);
        if (hasStatus(event, new String[]{"cancelled", "completed"})) {
            throw new IllegalStateException("Event already ended");
        }
        event.set("status", "cancelled");
        event.set("remarks", required(reason, "Reason"));
        releaseVenue(event);
        // Finance will process each verified payment as a separate refund request.
        for (Record registration : all("registration")) {
            if (registration.get("event").equals(id)
                    && registration.get("payment").equals("verified")) {
                Record newRefund = store.newRecord("refund");
                newRefund.set("registration", registration.id());
                newRefund.set("amount", event.get("fee"));
                newRefund.set("status", "pending");
                newRefund.set("reason", "Event cancelled");
                store.add(newRefund);
                registration.set("payment", "refund_pending");
            }
        }
        save();
    }
}
