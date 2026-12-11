package venueofficer;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.util.List;

/** Venue records and booking decisions owned by the Venue Officer. */
public final class VenueOfficerService extends SharedDataService {
    public VenueOfficerService(SharedDataService shared) {
        super(shared);
    }

    // A venue with active bookings cannot be deactivated or made too small.
    public synchronized void venue(String id, String name, String capacity,
            String location, String facilities, boolean active) throws IOException {
        role(Role.VENUE_OFFICER);
        Record venue = id.isBlank() ? store.newRecord("venue") : get("venue", id);
        int places = positive(capacity, "Capacity");
        for (Record event : all("event")) {
            boolean bookedHere = event.get("venue").equals(venue.id());
            boolean stillActive = List.of("submitted", "approved", "open", "closed")
                    .contains(event.get("status"));
            if (bookedHere && stillActive) {
                if (!active) throw new IllegalStateException("Venue has an active booking");
                if (places < event.number("capacity")) {
                    throw new IllegalStateException("Venue capacity is below a booked event");
                }
            }
        }
        venue.set("name", required(name, "Name")).set("capacity", places)
                .set("location", required(location, "Location"))
                .set("facilities", facilities).set("active", active);
        if (id.isBlank()) store.add(venue);
        save();
    }

    public synchronized void reviewVenue(String id, boolean approve, String reason)
            throws IOException {
        role(Role.VENUE_OFFICER);
        Record request = get("request", id);
        if (!request.get("status").equals("pending")) {
            throw new IllegalStateException("Request already reviewed");
        }
        Record event = event(request.get("event"));
        Record venue = get("venue", request.get("venue"));

        if (approve) {
            if (!venue.get("active").equals("true")
                    || venue.number("capacity") < event.number("capacity")) {
                throw new IllegalStateException("Venue unavailable or too small");
            }
            if (!List.of("submitted", "approved").contains(event.get("status"))) {
                throw new IllegalStateException("Event not submitted/approved");
            }
            if (!event.get("venue").isBlank()) {
                throw new IllegalStateException("Event already has a venue");
            }
            // Two time intervals overlap when each starts before the other ends.
            for (Record other : all("event")) {
                boolean sameVenue = other.get("venue").equals(venue.id());
                boolean activeBooking = !List.of("rejected", "cancelled")
                        .contains(other.get("status"));
                boolean overlap = date(event.get("start")).isBefore(date(other.get("end")))
                        && date(other.get("start")).isBefore(date(event.get("end")));
                if (!other.id().equals(event.id()) && sameVenue && activeBooking && overlap) {
                    throw new IllegalStateException("Venue booking overlaps: " + other.get("title"));
                }
            }
            event.set("venue", venue.id());
        }
        request.set("status", approve ? "approved" : "rejected").set("reason", reason);
        save();
    }
}
