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
    @Override protected String[][] summaryCards() {
        return new String[][] {
            {"PENDING PAYMENTS", String.valueOf(count("payment", "status", "pending")), "To verify"},
            {"VERIFIED", String.valueOf(count("payment", "status", "verified")), "Payment records"},
            {"PENDING REFUNDS", String.valueOf(count("refund", "status", "pending")), "To process"},
            {"REGISTRATIONS", String.valueOf(service.all("registration").size()), "Across events"}
        };
    }
    @Override protected void render(String section,JPanel page) {
        switch (section) {
            case "Payments": payments(page); break;
            case "Refunds": refunds(page); break;
            case "Balances": balances(page); break;
            case "Event Fees": fees(page); break;
            default: break;
        }
    }
    private void payments(JPanel page) {
        table(page,service.all("payment"),"registration","participant","amount","reference","status","reason");
        action(page,"Verify / reject",()->{
            Map<String,String> f=form("Payment decision","Payment ID","Decision (approve/reject)","Reason");
            if(f!=null) actions.reviewPayment(f.get("Payment ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
    }
    private void refunds(JPanel page) {
        table(page,service.all("refund"),"registration","amount","status","reason");
        action(page,"Mark paid / reject",()->{
            Map<String,String> f=form("Refund decision","Refund ID","Decision (approve/reject)","Reason");
            if(f!=null) actions.processRefund(f.get("Refund ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
    }
    private void balances(JPanel page) {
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
            summary(page,event.get("title"),"Payments: RM "+String.format("%.2f",paid)
                    +"   •   Refunds: RM "+String.format("%.2f",refunded)
                    +"   •   Outstanding: RM "+String.format("%.2f",outstanding));
        }
    }
    private void fees(JPanel page) {
        table(page,service.all("event"),"title","status","fee");
        action(page,"Set event fee",()->{
            Map<String,String> f=form("Event fee","Event ID","Fee (MYR)");
            if(f!=null) actions.setFee(f.get("Event ID"),f.get("Fee (MYR)"));
        });
    }
}
