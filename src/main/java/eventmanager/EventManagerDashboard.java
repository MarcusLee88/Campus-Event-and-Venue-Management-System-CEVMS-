package eventmanager;

import login.AuthenticationService;
import shared.Record;
import shared.Role;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Theme;
import javax.swing.*;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Window;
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
        note(page, "Select a user row to manage its account details.");
        JTable users=table(page,service.all("user"),"name","email","role","roleId","active");
        action(page,"Manage Selected Account",()->{
            int row=users.getSelectedRow();
            if(row<0) throw new IllegalArgumentException("Select a user in the table first");
            String id = users.getModel().getValueAt(users.convertRowIndexToModel(row), 0).toString();
            Record user=service.get("user",id);
            JTextField name = Theme.field();
            name.setText(user.get("name"));
            JTextField email = Theme.field();
            email.setText(user.get("email"));
            JTextField roleId = Theme.field();
            roleId.setText(user.get("roleId"));
            Role originalRole = Role.valueOf(user.get("role"));
            JComboBox<Role> roles=Theme.combo(Role.values());
            roles.setSelectedItem(originalRole);
            roles.addActionListener(e -> {
                if (roles.getSelectedItem() == originalRole) {
                    roleId.setText(user.get("roleId"));
                } else {
                    roleId.setText("");
                }
            });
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
            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.add(Theme.label("Account ID"));
            form.add(Theme.label(id));
            form.add(Theme.label("Name"));
            form.add(name);
            form.add(Theme.label("Email"));
            form.add(email);
            form.add(Theme.label("Role"));
            form.add(roles);
            form.add(Theme.label("Role ID (leave blank to generate)"));
            form.add(roleId);
            form.add(Theme.label("Status"));
            form.add(active);
            JButton reset = Theme.secondaryButton("Reset Password");
            reset.addActionListener(e -> resetPassword(SwingUtilities.getWindowAncestor(form), user));
            form.add(Theme.label("Password"));
            form.add(reset);
            if (Theme.confirm(window, "Manage Selected Account", form)) {
                actions.account(id, name.getText(), email.getText(), (Role) roles.getSelectedItem(),
                        roleId.getText(), active.isSelected());
                message("Account updated.");
            }
        });
    }

    private void resetPassword(Window parent, Record user) {
        JPasswordField newPassword = Theme.passwordField();
        JPasswordField confirmPassword = Theme.passwordField();
        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.add(Theme.label(user.get("name") + " (" + user.get("email") + ")"));
        form.add(Theme.label("New password (at least 8 characters)"));
        form.add(newPassword);
        form.add(Theme.label("Confirm new password"));
        form.add(confirmPassword);
        if (!Theme.confirm(parent, "Reset Password", form)) return;

        try {
            new AuthenticationService(service).resetPassword(user.id(), newPassword.getPassword(),
                    confirmPassword.getPassword());
            Theme.alert(parent, "Success", "Password reset.", Theme.SUCCESS);
        } catch (Exception e) {
            Theme.alert(parent, "Password reset failed", e.getMessage(), Theme.RED);
        }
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
