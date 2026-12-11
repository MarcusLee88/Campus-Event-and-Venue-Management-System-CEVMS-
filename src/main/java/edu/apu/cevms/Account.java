package edu.apu.cevms;

import edu.apu.cevms.roles.manager.EventManager;
import edu.apu.cevms.roles.organiser.EventOrganiser;
import edu.apu.cevms.roles.participant.Participant;
import edu.apu.cevms.roles.venue.VenueOfficer;
import edu.apu.cevms.roles.finance.FinanceOfficer;

/** Abstraction, inheritance, and overriding are used to give roles different access. */
public abstract class Account {
    private final Record data;
    protected Account(Record data) { this.data=data; }
    public final String id() { return data.id(); }
    public final String name() { return data.get("name"); }
    public final Record data() { return data; }
    public abstract Role role();
    public abstract String[] sections();
    public static Account from(Record row) {
        Role role=Role.valueOf(row.get("role"));
        return switch(role) {
            case EVENT_MANAGER -> new EventManager(row);
            case EVENT_ORGANISER -> new EventOrganiser(row);
            case PARTICIPANT -> new Participant(row);
            case VENUE_OFFICER -> new VenueOfficer(row);
            case FINANCE_OFFICER -> new FinanceOfficer(row);
        };
    }
}
