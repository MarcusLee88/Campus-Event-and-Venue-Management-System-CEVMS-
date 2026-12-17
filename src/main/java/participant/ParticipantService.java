package participant;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.time.LocalDateTime;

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
        Record registration = store.newRecord("registration");
        registration.set("event", eventId);
        registration.set("participant", current().id());
        registration.set("status", "registered");
        registration.set("payment", event.amount("fee") > 0 ? "pending" : "not_required");
        registration.set("attended", false);
        registration.set("confirmation", store.nextConfirmation());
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
        // Count backwards from the event start. The cutoff itself is too late.
        LocalDateTime start = date(event.get("start"));
        LocalDateTime cutoff = start.minusHours(hours);
        boolean beforeCutoff = LocalDateTime.now().isBefore(cutoff);
        if (registration.get("payment").equals("verified") && beforeCutoff) {
            Record newRefund = store.newRecord("refund");
            newRefund.set("registration", id);
            newRefund.set("amount", event.get("fee"));
            newRefund.set("status", "pending");
            newRefund.set("reason", "");
            store.add(newRefund);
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
        Record newPayment = store.newRecord("payment");
        newPayment.set("registration", registrationId);
        newPayment.set("participant", current().id());
        newPayment.set("amount", submittedAmount);
        newPayment.set("reference", required(reference, "Reference"));
        newPayment.set("status", "pending");
        newPayment.set("reason", "");
        store.add(newPayment);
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
        Record newFeedback = store.newRecord("feedback");
        newFeedback.set("event", eventId);
        newFeedback.set("participant", current().id());
        newFeedback.set("rating", score);
        newFeedback.set("comment", required(comment, "Comment"));
        store.add(newFeedback);
        save();
    }
}
