package eventorganiser;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.time.LocalDateTime;

/** Proposal, venue request, registration, attendance, and update rules. */
public final class EventOrganiserService extends SharedDataService {
    public EventOrganiserService(SharedDataService shared) {
        super(shared);
    }

    public Record createEvent(EventDetails details) throws IOException {
        role(Role.EVENT_ORGANISER);
        Record event = store.newRecord("event");
        event.set("organiser", current().id());
        event.set("status", "draft");
        event.set("remarks", "");
        event.set("venue", "");
        fillEventDetails(event, details);
        store.add(event);
        save();
        return event;
    }

    public void editEvent(String id, EventDetails details)
            throws IOException {
        Record event = event(id);
        owner(event);
        if (!hasStatus(event, new String[]{"draft", "rejected"})) {
            throw new IllegalStateException("Only draft or rejected events can be edited");
        }
        fillEventDetails(event, details);
        save();
    }

    // Creation and editing use the same checks, so the rules stay consistent.
    private void fillEventDetails(Record event, EventDetails details) {
        String title = required(details.title, "Title");
        get("category", required(details.category, "Category ID"));
        Record policy = get("policy", required(details.policy, "Policy ID"));
        LocalDateTime start = date(details.start);
        LocalDateTime end = date(details.end);
        LocalDateTime deadline = date(details.deadline);
        if (!end.isAfter(start) || deadline.isAfter(start)
                || !start.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Use a future start, end after start, and registration deadline no later than start");
        }
        int capacity = positive(details.capacity, "Capacity");
        if (capacity > policy.number("capacity")) {
            throw new IllegalArgumentException("Capacity exceeds policy limit");
        }
        double fee = money(details.fee);
        event.set("title", title);
        event.set("description", details.description);
        event.set("category", details.category);
        event.set("policy", details.policy);
        event.set("start", start);
        event.set("end", end);
        event.set("deadline", deadline);
        event.set("capacity", capacity);
        event.set("fee", fee);
    }

    public void submit(String id) throws IOException {
        Record event = event(id);
        owner(event);
        if (!hasStatus(event, new String[]{"draft", "rejected"})) {
            throw new IllegalStateException("Only draft/rejected events can be submitted");
        }
        event.set("status", "submitted");
        save();
    }

    public void requestVenue(String eventId, String venueId)
            throws IOException {
        Record event = event(eventId);
        owner(event);
        Record venue = get("venue", venueId);
        if (!venue.get("active").equals("true")) {
            throw new IllegalStateException("Venue inactive");
        }
        if (!hasStatus(event, new String[]{"submitted", "approved"})) {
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
        Record newRequest = store.newRecord("request");
        newRequest.set("event", eventId);
        newRequest.set("venue", venueId);
        newRequest.set("organiser", current().id());
        newRequest.set("status", "pending");
        newRequest.set("reason", "");
        store.add(newRequest);
        save();
    }

    public void registrationSwitch(String id, boolean open)
            throws IOException {
        Record event = event(id);
        owner(event);
        if (open) {
            // Both event approval and venue confirmation are required.
            if (!hasStatus(event, new String[]{"approved", "closed"})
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

    public void attendance(String id, boolean attended) throws IOException {
        Record registration = registration(id);
        Record event = event(registration.get("event"));
        owner(event);
        if (!registration.get("status").equals("registered")
                || hasStatus(event, new String[]{"cancelled", "rejected"})
                || date(event.get("start")).isAfter(LocalDateTime.now())) {
            throw new IllegalStateException("Attendance can be recorded for active events after they start");
        }
        registration.set("attended", attended);
        save();
    }

    public void update(String eventId, String message) throws IOException {
        Record event = event(eventId);
        owner(event);
        Record newUpdate = store.newRecord("update");
        newUpdate.set("event", eventId);
        newUpdate.set("message", required(message, "Message"));
        newUpdate.set("date", LocalDateTime.now());
        store.add(newUpdate);
        save();
    }
}
