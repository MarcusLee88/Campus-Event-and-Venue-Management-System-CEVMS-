package edu.apu.cevms.roles.venue;

import edu.apu.cevms.Account;
import edu.apu.cevms.Record;
import edu.apu.cevms.Role;

public final class VenueOfficer extends Account {
    public VenueOfficer(Record data) { super(data); }
    @Override public Role role() { return Role.VENUE_OFFICER; }
    @Override public String[] sections() { return new String[]{"Overview","Venues","Booking Requests","Schedule","Utilisation"}; }
}
