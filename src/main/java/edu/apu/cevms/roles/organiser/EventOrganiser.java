package edu.apu.cevms.roles.organiser;

import edu.apu.cevms.Account;
import edu.apu.cevms.Record;
import edu.apu.cevms.Role;

public final class EventOrganiser extends Account {
    public EventOrganiser(Record data) { super(data); }
    @Override public Role role() { return Role.EVENT_ORGANISER; }
    @Override public String[] sections() { return new String[]{"Overview","My Events","Venue Requests","Registrations","Updates & Feedback"}; }
}
