package edu.apu.cevms.roles.manager;

import edu.apu.cevms.Account;
import edu.apu.cevms.Record;
import edu.apu.cevms.Role;

public final class EventManager extends Account {
    public EventManager(Record data) { super(data); }
    @Override public Role role() { return Role.EVENT_MANAGER; }
    @Override public String[] sections() { return new String[]{"Overview","Proposals","Accounts","Categories","Policies","Trends"}; }
}
