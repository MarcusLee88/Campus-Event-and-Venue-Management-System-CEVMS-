package edu.apu.cevms.roles.manager;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import edu.apu.cevms.ui.RoleDashboard;
import edu.apu.cevms.auth.AuthenticationService;
import javax.swing.*;
import java.util.*;

/** Event Manager's own dashboard and actions. */
public final class EventManagerDashboard extends RoleDashboard {
    private final EventManagerService actions;
    public EventManagerDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new EventManagerService(service); }
    @Override protected void render(String section,JPanel page) {
        switch(section) {
            case "Proposals" -> proposals(page);
            case "Accounts" -> accounts(page);
            case "Categories" -> categories(page);
            case "Policies" -> policies(page);
            case "Trends" -> trends(page);
        }
    }
    private void proposals(JPanel page) {
        table(page,service.all("event"),"title","organiser","start","status","remarks","venue");
        action(page,"Approve / reject",()->{
            Map<String,String> f=form("Review proposal","Event ID","Decision (approve/reject)","Remarks");
            if(f!=null) actions.reviewEvent(f.get("Event ID"),decision(f.get("Decision (approve/reject)")),f.get("Remarks"));
        });
        action(page,"Cancel event",()->{
            Map<String,String> f=form("Cancel event","Event ID","Reason");
            if(f!=null) actions.cancelEvent(f.get("Event ID"),f.get("Reason"));
        });
    }
    private void accounts(JPanel page) {
        table(page,service.all("user"),"name","email","role","active");
        action(page,"Create organiser / officer account",()->{
            Map<String,String> f=form("New user","Name","Email","Password","Role (EVENT_ORGANISER/VENUE_OFFICER/FINANCE_OFFICER)");
            if(f!=null) new AuthenticationService(service).createUser(f.get("Name"),f.get("Email"),f.get("Password").toCharArray(),Role.valueOf(f.get("Role (EVENT_ORGANISER/VENUE_OFFICER/FINANCE_OFFICER)").trim().toUpperCase()));
        });
        action(page,"Change role / active status",()->{
            Map<String,String> f=form("Account","User ID","Role (EVENT_MANAGER/EVENT_ORGANISER/PARTICIPANT/VENUE_OFFICER/FINANCE_OFFICER)","Active (true/false)");
            if(f!=null) actions.account(f.get("User ID"),Role.valueOf(f.get("Role (EVENT_MANAGER/EVENT_ORGANISER/PARTICIPANT/VENUE_OFFICER/FINANCE_OFFICER)").trim().toUpperCase()),Boolean.parseBoolean(f.get("Active (true/false)")));
        });
    }
    private void categories(JPanel page) {
        table(page,service.all("category"),"name","active");
        action(page,"Add category",()->{
            Map<String,String> f=form("Category","Name");
            if(f!=null) actions.category(f.get("Name"));
        });
    }
    private void policies(JPanel page) {
        table(page,service.all("policy"),"name","capacity","refundHours");
        action(page,"Add policy",()->{
            Map<String,String> f=form("Capacity and refund policy","Name","Maximum capacity","Refund hours before event");
            if(f!=null) actions.policy(f.get("Name"),f.get("Maximum capacity"),f.get("Refund hours before event"));
        });
    }
    private void trends(JPanel page) {
        List<Record> events=service.all("event");
        table(page,events,"title","start","status","capacity");
        note(page,"Event status and attendance totals:");
        for(Record event:events) {
            int attended=0;
            for(Record registration:service.all("registration"))
                if(registration.get("event").equals(event.id()) && registration.get("attended").equals("true")) attended++;
            note(page,event.get("title")+"  |  "+event.get("status")+"  |  registered: "+service.activeRegistrations(event.id())+"  |  attended: "+attended);
        }
    }
}
