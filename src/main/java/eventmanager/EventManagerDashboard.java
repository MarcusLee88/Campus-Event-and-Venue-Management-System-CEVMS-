package eventmanager;

import shared.Record;
import shared.Role;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Theme;
import javax.swing.*;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.*;

/** Event Manager's own dashboard and actions. */
public final class EventManagerDashboard extends RoleDashboard {
    private final EventManagerService actions;
    public EventManagerDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new EventManagerService(service); }
    @Override protected String[][] summaryCards() {
        return new String[][] {
            {"TOTAL EVENTS", String.valueOf(service.all("event").size()), "All proposals"},
            {"AWAITING REVIEW", String.valueOf(count("event", "status", "submitted")), "Submitted events"},
            {"OPEN EVENTS", String.valueOf(count("event", "status", "open")), "Taking registrations"},
            {"ATTENDANCE", String.valueOf(count("registration", "attended", "true")), "Marked present"}
        };
    }
    @Override protected void render(String section,JPanel page) {
        switch (section) {
            case "Proposals": proposals(page); break;
            case "Accounts": accounts(page); break;
            case "Categories": categories(page); break;
            case "Policies": policies(page); break;
            case "Trends": trends(page); break;
            default: break;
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
        note(page,"Every new account starts as Participant. Select a user row to assign any role, including Event Manager.");
        JTable users=table(page,service.all("user"),"name","email","role","roleId","active");
        action(page,"Change selected user's role",()->{
            int row=users.getSelectedRow();
            if(row<0) throw new IllegalArgumentException("Select a user in the table first");
            String id=users.getValueAt(row,0).toString();
            Record user=service.get("user",id);
            JComboBox<Role> roles=Theme.combo(Role.values());
            roles.setSelectedItem(Role.valueOf(user.get("role")));
            roles.setFont(ui.Theme.font(14,false));
            roles.setRenderer((list,value,index,selected,focus)->{
                JLabel label=new JLabel(value==null?"":value.label());
                label.setOpaque(true);
                label.setFont(ui.Theme.font(14,false));
                label.setBorder(BorderFactory.createEmptyBorder(6,10,6,10));
                label.setBackground(selected?ui.Theme.PALE:Color.WHITE);
                return label;
            });
            JCheckBox active=new JCheckBox("Account active",user.get("active").equals("true"));
            JPanel form=new JPanel(new GridLayout(0,1,8,8));
            form.add(new JLabel("User: "+user.get("name")+" ("+user.get("email")+")"));
            form.add(new JLabel("Assign role"));
            form.add(roles);
            form.add(active);
            if(Theme.confirm(window,"Manage account",form))
                actions.account(id,(Role)roles.getSelectedItem(),active.isSelected());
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
            summary(page,event.get("title"),"Status: "+event.get("status")
                    +"   •   Registered: "+service.activeRegistrations(event.id())
                    +"   •   Attended: "+attended);
        }
    }
}
