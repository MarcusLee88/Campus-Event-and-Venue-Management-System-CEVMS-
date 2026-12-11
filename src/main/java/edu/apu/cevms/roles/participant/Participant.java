package edu.apu.cevms.roles.participant;

import edu.apu.cevms.Account;
import edu.apu.cevms.Record;
import edu.apu.cevms.Role;

public final class Participant extends Account {
    public Participant(Record data) { super(data); }
    @Override public Role role() { return Role.PARTICIPANT; }
    @Override public String[] sections() { return new String[]{"Overview","Find Events","My Registrations","History & Feedback","Profile"}; }
}
