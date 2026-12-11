package edu.apu.cevms;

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
            case EVENT_MANAGER -> new Manager(row);
            case EVENT_ORGANISER -> new Organiser(row);
            case PARTICIPANT -> new Participant(row);
            case VENUE_OFFICER -> new VenueOfficer(row);
            case FINANCE_OFFICER -> new FinanceOfficer(row);
        };
    }
    private static final class Manager extends Account { Manager(Record r){super(r);} public Role role(){return Role.EVENT_MANAGER;} public String[] sections(){return new String[]{"Overview","Proposals","Accounts","Categories","Policies","Trends"};} }
    private static final class Organiser extends Account { Organiser(Record r){super(r);} public Role role(){return Role.EVENT_ORGANISER;} public String[] sections(){return new String[]{"Overview","My Events","Venue Requests","Registrations","Updates & Feedback"};} }
    private static final class Participant extends Account { Participant(Record r){super(r);} public Role role(){return Role.PARTICIPANT;} public String[] sections(){return new String[]{"Overview","Find Events","My Registrations","History & Feedback","Profile"};} }
    private static final class VenueOfficer extends Account { VenueOfficer(Record r){super(r);} public Role role(){return Role.VENUE_OFFICER;} public String[] sections(){return new String[]{"Overview","Venues","Booking Requests","Schedule","Utilisation"};} }
    private static final class FinanceOfficer extends Account { FinanceOfficer(Record r){super(r);} public Role role(){return Role.FINANCE_OFFICER;} public String[] sections(){return new String[]{"Overview","Payments","Refunds","Balances","Event Fees"};} }
}
