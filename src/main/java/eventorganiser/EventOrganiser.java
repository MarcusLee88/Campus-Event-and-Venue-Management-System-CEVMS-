package eventorganiser;

import shared.Account;
import shared.Record;
import shared.Role;

/** Account type and menu sections for the Event Organiser. */
public final class EventOrganiser extends Account {
    public EventOrganiser(Record data) { super(data); }
    @Override public Role role() { return Role.EVENT_ORGANISER; }
    @Override public String[] sections() { return new String[]{"Overview","My Events","Venue Requests","Registrations","Updates & Feedback","Profile"}; }
}
