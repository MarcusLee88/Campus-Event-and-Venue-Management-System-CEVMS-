package participant;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

/** Registration, withdrawal, payment submission, and feedback rules. */
public final class ParticipantService extends SharedDataService {
    public ParticipantService(SharedDataService shared) {
        super(shared);
    }

    public Record register(String eventId) throws IOException {
        role(Role.PARTICIPANT);
        Record event = event(eventId);
        if (!event.get("status").equals("open")
                || !date(event.get("deadline")).isAfter(LocalDateTime.now())) {
            throw new IllegalStateException("Registration closed");
        }
        // Any previous registration blocks duplicates for the same participant/event.
        for (Record row : all("registration")) {
            if (row.get("event").equals(eventId)
                    && row.get("participant").equals(current().id())) {
                throw new IllegalStateException("Already registered for this event");
            }
        }
        if (activeRegistrations(eventId) >= event.number("capacity")) {
            throw new IllegalStateException("Event full");
        }
        Record registration = store.newRecord("registration")
                .set("event", eventId).set("participant", current().id())
                .set("status", "registered")
                .set("payment", event.amount("fee") > 0 ? "pending" : "not_required")
                .set("attended", false)
                .set("confirmation", UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        store.add(registration);
        save();
        return registration;
    }

    public void withdraw(String id) throws IOException {
        role(Role.PARTICIPANT);
        Record registration = registration(id);
        Record event = event(registration.get("event"));
        if (!registration.get("participant").equals(current().id())
                || !registration.get("status").equals("registered")) {
            throw new IllegalStateException("Registration not available");
        }
        if (!date(event.get("start")).isAfter(LocalDateTime.now())) {
            throw new IllegalStateException("Event already started");
        }
        registration.set("status", "withdrawn");
        // A refund request is created only for a verified payment before the cutoff.
        int hours = get("policy", event.get("policy")).number("refundHours");
        boolean beforeCutoff = LocalDateTime.now().isBefore(date(event.get("start")).minusHours(hours));
        if (registration.get("payment").equals("verified") && beforeCutoff) {
            store.add(store.newRecord("refund").set("registration", id)
                    .set("amount", event.get("fee")).set("status", "pending").set("reason", ""));
            registration.set("payment", "refund_pending");
        }
        save();
    }

    public void submitPayment(String registrationId, String amount, String reference)
            throws IOException {
        role(Role.PARTICIPANT);
        Record registration = registration(registrationId);
        String payment = registration.get("payment");
        boolean canSubmit = payment.equals("pending") || payment.equals("rejected");
        if (!registration.get("participant").equals(current().id())
                || !registration.get("status").equals("registered")
                || !canSubmit) {
            throw new IllegalStateException("Payment not available");
        }
        double submittedAmount = money(amount);
        if (submittedAmount != event(registration.get("event")).amount("fee")) {
            throw new IllegalArgumentException("Amount must match event fee");
        }
        store.add(store.newRecord("payment").set("registration", registrationId)
                .set("participant", current().id()).set("amount", submittedAmount)
                .set("reference", required(reference, "Reference"))
                .set("status", "pending").set("reason", ""));
        registration.set("payment", "submitted");
        save();
    }

    public void feedback(String eventId, String rating, String comment)
            throws IOException {
        role(Role.PARTICIPANT);
        int score = positive(rating, "Rating");
        if (score > 5) throw new IllegalArgumentException("Rating is 1 to 5");
        boolean attended = false;
        for (Record registration : all("registration")) {
            if (registration.get("event").equals(eventId)
                    && registration.get("participant").equals(current().id())
                    && registration.get("attended").equals("true")) {
                attended = true;
            }
        }
        if (!attended) throw new IllegalStateException("Only attendees can leave feedback");
        // One participant can submit feedback once per event.
        for (Record row : all("feedback")) {
            if (row.get("event").equals(eventId)
                    && row.get("participant").equals(current().id())) {
                throw new IllegalStateException("Feedback already submitted");
            }
        }
        store.add(store.newRecord("feedback").set("event", eventId)
                .set("participant", current().id()).set("rating", score)
                .set("comment", required(comment, "Comment")));
        save();
    }
}
