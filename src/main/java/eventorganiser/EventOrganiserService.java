package eventorganiser;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/** Proposal, venue request, registration, attendance, and update rules. */
public final class EventOrganiserService extends SharedDataService {
    public EventOrganiserService(SharedDataService shared) {
        super(shared);
    }

    public synchronized Record createEvent(Map<String, String> fields) throws IOException {
        role(Role.EVENT_ORGANISER);
        String title = required(fields.get("title"), "Title");
        get("category", required(fields.get("category"), "Category ID"));
        Record policy = get("policy", required(fields.get("policy"), "Policy ID"));
        LocalDateTime start = date(fields.get("start"));
        LocalDateTime end = date(fields.get("end"));
        LocalDateTime deadline = date(fields.get("deadline"));
        // Events must be in the future, with the deadline no later than the start.
        if (!end.isAfter(start) || deadline.isAfter(start)
                || !start.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Use a future start, end after start, and registration deadline no later than start");
        }
        int capacity = positive(fields.get("capacity"), "Capacity");
        if (capacity > policy.number("capacity")) {
            throw new IllegalArgumentException("Capacity exceeds policy limit");
        }
        Record event = store.newRecord("event")
                .set("organiser", current().id()).set("title", title)
                .set("description", fields.getOrDefault("description", ""))
                .set("category", fields.get("category")).set("policy", fields.get("policy"))
                .set("start", start).set("end", end).set("deadline", deadline)
                .set("capacity", capacity).set("fee", money(fields.get("fee")))
                .set("status", "draft").set("remarks", "").set("venue", "");
        store.add(event);
        save();
        return event;
    }

    public synchronized void editEvent(String id, Map<String, String> fields)
            throws IOException {
        Record event = event(id);
        owner(event);
        if (!List.of("draft", "rejected").contains(event.get("status"))) {
            throw new IllegalStateException("Only draft or rejected events can be edited");
        }
        if (!fields.containsKey("title")) {
            throw new IllegalArgumentException("Missing event fields");
        }
        get("category", required(fields.get("category"), "Category ID"));
        Record policy = get("policy", required(fields.get("policy"), "Policy ID"));
        LocalDateTime start = date(fields.get("start"));
        LocalDateTime end = date(fields.get("end"));
        LocalDateTime deadline = date(fields.get("deadline"));
        if (!end.isAfter(start) || deadline.isAfter(start)
                || !start.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid event dates");
        }
        int capacity = positive(fields.get("capacity"), "Capacity");
        if (capacity > policy.number("capacity")) {
            throw new IllegalArgumentException("Capacity exceeds policy limit");
        }
        event.set("title", required(fields.get("title"), "Title"))
                .set("description", fields.getOrDefault("description", ""))
                .set("category", fields.get("category")).set("policy", fields.get("policy"))
                .set("start", start).set("end", end).set("deadline", deadline)
                .set("capacity", capacity).set("fee", money(fields.get("fee")));
        save();
    }

    public synchronized void submit(String id) throws IOException {
        Record event = event(id);
        owner(event);
        if (!List.of("draft", "rejected").contains(event.get("status"))) {
            throw new IllegalStateException("Only draft/rejected events can be submitted");
        }
        event.set("status", "submitted");
        save();
    }

    public synchronized void requestVenue(String eventId, String venueId)
            throws IOException {
        Record event = event(eventId);
        owner(event);
        Record venue = get("venue", venueId);
        if (!venue.get("active").equals("true")) {
            throw new IllegalStateException("Venue inactive");
        }
        if (!List.of("submitted", "approved").contains(event.get("status"))) {
            throw new IllegalStateException("Submit the proposal first");
        }
        if (!event.get("venue").isBlank()) {
            throw new IllegalStateException("Venue already confirmed");
        }
        for (Record request : all("request")) {
            if (request.get("event").equals(eventId)
                    && request.get("status").equals("pending")) {
                throw new IllegalStateException("A venue request is pending");
            }
        }
        // A request does not reserve the venue until the Venue Officer approves it.
        store.add(store.newRecord("request").set("event", eventId)
                .set("venue", venueId).set("organiser", current().id())
                .set("status", "pending").set("reason", ""));
        save();
    }

    public synchronized void registrationSwitch(String id, boolean open)
            throws IOException {
        Record event = event(id);
        owner(event);
        if (open) {
            // Both event approval and venue confirmation are required.
            if (!List.of("approved", "closed").contains(event.get("status"))
                    || event.get("venue").isBlank()) {
                throw new IllegalStateException("Manager approval and confirmed venue required");
            }
            if (!date(event.get("deadline")).isAfter(LocalDateTime.now())) {
                throw new IllegalStateException("Registration deadline passed");
            }
            if (event.number("capacity") > get("venue", event.get("venue")).number("capacity")) {
                throw new IllegalStateException("Venue too small");
            }
            event.set("status", "open");
        } else {
            if (!event.get("status").equals("open")) {
                throw new IllegalStateException("Registration is not open");
            }
            event.set("status", "closed");
        }
        save();
    }

    public synchronized void attendance(String id, boolean attended) throws IOException {
        Record registration = registration(id);
        Record event = event(registration.get("event"));
        owner(event);
        if (!registration.get("status").equals("registered")
                || List.of("cancelled", "rejected").contains(event.get("status"))
                || date(event.get("start")).isAfter(LocalDateTime.now())) {
            throw new IllegalStateException("Attendance can be recorded for active events after they start");
        }
        registration.set("attended", attended);
        save();
    }

    public synchronized void update(String eventId, String message) throws IOException {
        Record event = event(eventId);
        owner(event);
        store.add(store.newRecord("update").set("event", eventId)
                .set("message", required(message, "Message"))
                .set("date", LocalDateTime.now()));
        save();
    }
}
