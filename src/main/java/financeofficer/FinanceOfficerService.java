package financeofficer;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.util.List;

/** Payment, refund, and event fee rules owned by the Finance Officer. */
public final class FinanceOfficerService extends SharedDataService {
    public FinanceOfficerService(SharedDataService shared) {
        super(shared);
    }

    // The decision is copied to the participant's registration payment status.
    public synchronized void reviewPayment(String id, boolean approve, String reason)
            throws IOException {
        role(Role.FINANCE_OFFICER);
        Record payment = get("payment", id);
        Record registration = registration(payment.get("registration"));
        if (!payment.get("status").equals("pending")
                || !registration.get("status").equals("registered")) {
            throw new IllegalStateException("Payment cannot be reviewed");
        }
        payment.set("status", approve ? "verified" : "rejected").set("reason", reason);
        registration.set("payment", approve ? "verified" : "rejected");
        save();
    }

    // Refund requests are created by qualifying withdrawals or cancellations.
    public synchronized void processRefund(String id, boolean paid, String reason)
            throws IOException {
        role(Role.FINANCE_OFFICER);
        Record refund = get("refund", id);
        if (!refund.get("status").equals("pending")) {
            throw new IllegalStateException("Refund already processed");
        }
        refund.set("status", paid ? "paid" : "rejected").set("reason", reason);
        registration(refund.get("registration")).set("payment", paid ? "refunded" : "verified");
        save();
    }

    // The fee is fixed once a participant has registered or registration has opened.
    public synchronized void setFee(String eventId, String amount) throws IOException {
        role(Role.FINANCE_OFFICER);
        Record event = event(eventId);
        for (Record row : all("registration")) {
            if (row.get("event").equals(eventId)) {
                throw new IllegalStateException("Fee locked after the first registration");
            }
        }
        if (List.of("open", "closed", "completed", "cancelled").contains(event.get("status"))) {
            throw new IllegalStateException("Fee locked for this event");
        }
        event.set("fee", money(amount));
        save();
    }
}
