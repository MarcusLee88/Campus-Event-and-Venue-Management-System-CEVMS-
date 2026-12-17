package financeofficer;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import javax.swing.*;
import java.util.*;

/** Finance review and event-wise summaries. */
public final class FinanceOfficerDashboard extends RoleDashboard {
    private final FinanceOfficerService actions;

    public FinanceOfficerDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        super(service, window, application);
        actions = new FinanceOfficerService(service);
    }

    @Override
    public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override
    protected int[] summaryCounts() {
        return new int[] {
            count("payment", "status", "pending"),
            count("payment", "status", "verified"),
            count("refund", "status", "pending"),
            service.all("registration").size()
        };
    }
    @Override
    protected JPanel render(String section) {
        switch (section) {
            case "Overview": return overview();
            case "Payments": return payments();
            case "Refunds": return refunds();
            case "Balances": return balances();
            case "Event Fees": return fees();
            default: throw new IllegalArgumentException("Unknown page " + section);
        }
    }
    private JPanel payments() {
        PaymentsPage page = new PaymentsPage();
        table(page.records1, service.all("payment"),
                new String[]{"registration", "participant", "amount", "reference", "status", "reason"});
        page.dashboard = this;
        return page;
    }

    private JPanel refunds() {
        RefundsPage page = new RefundsPage();
        table(page.records1, service.all("refund"), new String[]{"registration", "amount", "status", "reason"});
        page.dashboard = this;
        return page;
    }

    private JPanel balances() {
        BalancesPage page = new BalancesPage();
        for (Record event:service.all("event")) {
            double paid = 0, refunded = 0, outstanding = 0;
            for (Record registration:service.all("registration")) {
                if (!registration.get("event").equals(event.id())) continue;
                String status = registration.get("payment");
                boolean unpaid = status.equals("pending") || status.equals("submitted") || status.equals("rejected");
                if (registration.get("status").equals("registered") && unpaid) {
                    outstanding += event.amount("fee");
                }
                paid += totalAmount("payment", registration.id(), "verified");
                refunded += totalAmount("refund", registration.id(), "paid");
            }
            summary(page.summaries, event.get("title"), "Payments: RM "+String.format("%.2f", paid)
                    +"   •   Refunds: RM "+String.format("%.2f", refunded)
                    +"   •   Outstanding: RM "+String.format("%.2f", outstanding));
        }
        return page;
    }

    private double totalAmount(String type, String registrationId, String status) {
        double total = 0;
        for (Record row : service.all(type)) {
            if (row.get("registration").equals(registrationId) && row.get("status").equals(status)) {
                total += row.amount("amount");
            }
        }
        return total;
    }

    private JPanel fees() {
        EventFeesPage page = new EventFeesPage();
        table(page.records1, service.all("event"), new String[]{"title", "status", "fee"});
        page.dashboard = this;
        return page;
    }

    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(new JLabel[]{page.number0, page.number1, page.number2, page.number3});

        page.note1.setText(page.note1.getText() + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page.records1, service.all("event"),
                new String[]{"title", "start", "status", "capacity", "fee", "venue"});
        return page;
    }

    void verifyReject() throws Exception {
        PaymentDecisionForm dialog = new PaymentDecisionForm();
        if (!confirmForm("Payment decision", dialog, 3)) return;
        String paymentId = dialog.paymentId.getText().trim();
        String decisionApproveReject = dialog.decisionApproveReject.getSelectedItem().toString();
        String reason = dialog.reason.getText().trim();
        actions.reviewPayment(paymentId, decision(decisionApproveReject), reason);
    }

    void markPaidReject() throws Exception {
        RefundDecisionForm dialog = new RefundDecisionForm();
        if (!confirmForm("Refund decision", dialog, 3)) return;
        String refundId = dialog.refundId.getText().trim();
        String decisionApproveReject = dialog.decisionApproveReject.getSelectedItem().toString();
        String reason = dialog.reason.getText().trim();
        actions.processRefund(refundId, decision(decisionApproveReject), reason);
    }

    void setEventFee() throws Exception {
        EventFeeForm dialog = new EventFeeForm();
        if (!confirmForm("Event fee", dialog, 2)) return;
        String eventId = dialog.eventId.getText().trim();
        String feeMyr = dialog.feeMyr.getText().trim();
        actions.setFee(eventId, feeMyr);
    }
}
