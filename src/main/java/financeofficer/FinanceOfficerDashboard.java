package financeofficer;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import javax.swing.*;
import java.util.*;

/** Finance review and event-wise summaries. */
public final class FinanceOfficerDashboard extends RoleDashboard {
    private final FinanceOfficerService actions;
    public FinanceOfficerDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new FinanceOfficerService(service); }
    @Override public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override protected int[] summaryCounts() {
        return new int[] {
            count("payment", "status", "pending"),
            count("payment", "status", "verified"),
            count("refund", "status", "pending"),
            service.all("registration").size()
        };
    }
    @Override protected JPanel render(String section) {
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
        table(page.records1,service.all("payment"),"registration","participant","amount","reference","status","reason");
        action(page.verifyRejectButton, ()->{
            PaymentDecisionForm dialog = new PaymentDecisionForm();
            Map<String,String> f = form("Payment decision", dialog,
                    new String[]{"Payment ID", "Decision (approve/reject)", "Reason"},
                    dialog.paymentId, dialog.decisionApproveReject, dialog.reason);
            if(f!=null) actions.reviewPayment(f.get("Payment ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
        return page;
    }

    private JPanel refunds() {
        RefundsPage page = new RefundsPage();
        table(page.records1,service.all("refund"),"registration","amount","status","reason");
        action(page.markPaidRejectButton, ()->{
            RefundDecisionForm dialog = new RefundDecisionForm();
            Map<String,String> f = form("Refund decision", dialog,
                    new String[]{"Refund ID", "Decision (approve/reject)", "Reason"},
                    dialog.refundId, dialog.decisionApproveReject, dialog.reason);
            if(f!=null) actions.processRefund(f.get("Refund ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
        return page;
    }

    private JPanel balances() {
        BalancesPage page = new BalancesPage();
        for(Record event:service.all("event")) {
            double paid=0, refunded=0, outstanding=0;
            for(Record registration:service.all("registration")) {
                if(!registration.get("event").equals(event.id())) continue;
                if(registration.get("status").equals("registered") && List.of("pending","submitted","rejected").contains(registration.get("payment"))) outstanding+=event.amount("fee");
                for(Record payment:service.all("payment"))
                    if(payment.get("registration").equals(registration.id()) && payment.get("status").equals("verified")) paid+=payment.amount("amount");
                for(Record refund:service.all("refund"))
                    if(refund.get("registration").equals(registration.id()) && refund.get("status").equals("paid")) refunded+=refund.amount("amount");
            }
            summary(page.summaries,event.get("title"),"Payments: RM "+String.format("%.2f",paid)
                    +"   •   Refunds: RM "+String.format("%.2f",refunded)
                    +"   •   Outstanding: RM "+String.format("%.2f",outstanding));
        }
        return page;
    }

    private JPanel fees() {
        EventFeesPage page = new EventFeesPage();
        table(page.records1,service.all("event"),"title","status","fee");
        action(page.setEventFeeButton, ()->{
            EventFeeForm dialog = new EventFeeForm();
            Map<String,String> f = form("Event fee", dialog,
                    new String[]{"Event ID", "Fee (MYR)"},
                    dialog.eventId, dialog.feeMyr);
            if(f!=null) actions.setFee(f.get("Event ID"),f.get("Fee (MYR)"));
        });
        return page;
    }

    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(page.number0, page.number1, page.number2, page.number3);


        page.note1.setText(page.note1.getText() + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page.records1, service.all("event"), "title", "start", "status", "capacity", "fee", "venue");
        return page;
    }


}
