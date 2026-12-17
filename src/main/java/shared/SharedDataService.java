package shared;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

/** Shared records, session state, and validation used by the five role services. */
public class SharedDataService {
    protected final TextStore store;
    private final SharedDataService root;
    private Account current;

    // The application creates this object once. All role services reuse it.
    public SharedDataService(Path dataFile) throws IOException {
        root = this;
        store = new TextStore(dataFile);
        seed();
    }

    // A role service shares the original store and signed-in user.
    protected SharedDataService(SharedDataService shared) {
        root = shared.root;
        store = shared.store;
    }

    public Account current() {
        return root.current;
    }

    protected void setCurrent(Account user) {
        root.current = user;
    }

    public void logout() {
        setCurrent(null);
    }

    public List<Record> all(String type) {
        return store.all(type);
    }

    public Record get(String type, String id) {
        return store.find(type, id);
    }

    // Starter records are written only when that record type is empty.
    private void seed() throws IOException {
        if (all("policy").isEmpty()) {
            Record newPolicy = store.newRecord("policy");
            newPolicy.set("name", "Standard");
            newPolicy.set("capacity", 500);
            newPolicy.set("refundHours", 48);
            store.add(newPolicy);
        }
        if (all("category").isEmpty()) {
            for (String name : new String[]{"Academic", "Sports", "Culture", "Technology", "Community"}) {
                Record newCategory = store.newCategory(name);
                newCategory.set("name", name);
                newCategory.set("active", true);
                store.add(newCategory);
            }
        }
        store.save();
    }

    // Check whether a record is in one of the allowed states.
    protected static boolean hasStatus(Record record, String[] states) {
        String status = record.get("status");
        for (String state : states) {
            if (status.equals(state)) return true;
        }
        return false;
    }

    protected static String required(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " is required");
        }
        return value.trim();
    }

    protected static int positive(String value, String label) {
        try {
            int number = Integer.parseInt(value);
            if (number > 0) return number;
        } catch (NumberFormatException ignored) {
            // Show the same friendly message for text and non-positive numbers.
        }
        throw new IllegalArgumentException(label + " must be a positive whole number");
    }

    protected static int nonnegative(String value, String label) {
        try {
            int number = Integer.parseInt(value);
            if (number >= 0) return number;
        } catch (NumberFormatException ignored) {
            // Show the same friendly message for text and negative numbers.
        }
        throw new IllegalArgumentException(label + " must be zero or more");
    }

    protected static double money(String value) {
        try {
            double amount = Double.parseDouble(value);
            if (Double.isFinite(amount) && amount >= 0) {
                return Math.round(amount * 100.0) / 100.0;
            }
        } catch (NumberFormatException ignored) {
            // The form displays a useful validation message below.
        }
        throw new IllegalArgumentException("Fee/amount must be zero or more");
    }

    protected static LocalDateTime date(String value) {
        try {
            return LocalDateTime.parse(value);
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Use date and time format YYYY-MM-DDTHH:MM (for example 2027-01-15T09:00)");
        }
    }

    // Check access again in the service, even though the UI shows role-specific buttons.
    protected void role(Role wanted) {
        Account user = current();
        if (user == null || user.role() != wanted || !user.data().get("active").equals("true")) {
            throw new IllegalStateException(wanted.label() + " access required");
        }
    }

    protected void owner(Record event) {
        role(Role.EVENT_ORGANISER);
        if (!event.get("organiser").equals(current().id())) {
            throw new IllegalStateException("This event belongs to another organiser");
        }
    }

    protected Record event(String id) {
        return get("event", id);
    }

    protected Record registration(String id) {
        return get("registration", id);
    }

    protected void save() throws IOException {
        store.save();
    }

    // Each user has a stable US ID and a separate code for their current role.
    protected String nextRoleId(Role role) {
        int highest = 0;
        String prefix = role.prefix();
        for (Record user : all("user")) {
            String roleId = user.get("roleId");
            if (!roleId.startsWith(prefix)) continue;
            String suffix = roleId.substring(prefix.length());
            if (TextStore.isDigits(suffix)) {
                highest = Math.max(highest, Integer.parseInt(suffix));
            }
        }
        return prefix + String.format(Locale.ROOT, "%02d", highest + 1);
    }

    // Only active registrations use an event's places.
    public int activeRegistrations(String eventId) {
        int count = 0;
        for (Record row : all("registration")) {
            if (row.get("event").equals(eventId) && row.get("status").equals("registered")) {
                count++;
            }
        }
        return count;
    }
}
