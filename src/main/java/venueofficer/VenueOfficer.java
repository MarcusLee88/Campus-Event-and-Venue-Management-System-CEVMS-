package venueofficer;

import shared.Account;
import shared.Record;
import shared.Role;

/** Account type and menu sections for the Venue Officer. */
public final class VenueOfficer extends Account {
    public VenueOfficer(Record data) { super(data); }
    @Override public Role role() { return Role.VENUE_OFFICER; }
    @Override public String[] sections() { return new String[]{"Overview","Venues","Booking Requests","Schedule","Utilisation","Profile"}; }
}
