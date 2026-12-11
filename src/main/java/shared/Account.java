package shared;

import eventmanager.EventManager;
import eventorganiser.EventOrganiser;
import participant.Participant;
import venueofficer.VenueOfficer;
import financeofficer.FinanceOfficer;

/** Abstraction, inheritance, and overriding are used to give roles different access. */
public abstract class Account {
    private final Record data;
    protected Account(Record data) { this.data=data; }
    public final String id() { return data.id(); }
    public final String name() { return data.get("name"); }
    public final Record data() { return data; }
    public abstract Role role();
    public abstract String[] sections();
    // Polymorphism: the saved role decides which Account subclass and menu are used.
    public static Account from(Record row) {
        Role role=Role.valueOf(row.get("role"));
        switch (role) {
            case EVENT_MANAGER: return new EventManager(row);
            case EVENT_ORGANISER: return new EventOrganiser(row);
            case PARTICIPANT: return new Participant(row);
            case VENUE_OFFICER: return new VenueOfficer(row);
            case FINANCE_OFFICER: return new FinanceOfficer(row);
            default: throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}
