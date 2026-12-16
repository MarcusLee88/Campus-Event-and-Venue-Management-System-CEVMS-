package eventmanager;

import shared.Account;
import shared.Record;
import shared.Role;

/** Account type and menu sections for the Event Manager. */
public final class EventManager extends Account {
    public EventManager(Record data) { super(data); }
    @Override public Role role() { return Role.EVENT_MANAGER; }
    @Override public String[] sections() { return new String[]{"Overview","Proposals","Accounts","Categories","Policies","Trends","Profile"}; }
}
