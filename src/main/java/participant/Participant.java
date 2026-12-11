package participant;

import shared.Account;
import shared.Record;
import shared.Role;

/** Account type and menu sections for the Participant. */
public final class Participant extends Account {
    public Participant(Record data) { super(data); }
    @Override public Role role() { return Role.PARTICIPANT; }
    @Override public String[] sections() { return new String[]{"Overview","Find Events","My Registrations","History & Feedback","Profile"}; }
}
