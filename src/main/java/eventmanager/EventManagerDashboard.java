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
    @Override public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override protected int[] summaryCounts() {
        return new int[] {
            service.all("event").size(),
            count("event", "status", "submitted"),
            count("event", "status", "open"),
            count("registration", "attended", "true")
        };
    }
    @Override protected JPanel render(String section) {
        switch (section) {
            case "Overview": return overview();
            case "Proposals": return proposals();
            case "Accounts": return accounts();
            case "Categories": return categories();
            case "Policies": return policies();
            case "Trends": return trends();
            default: throw new IllegalArgumentException("Unknown page " + section);
        }
    }
    private JPanel proposals() {
        ProposalsPage page = new ProposalsPage();
        table(page.records1,service.all("event"),"title","organiser","start","status","remarks","venue");
        action(page.approveRejectButton, ()->{
            ReviewProposalForm dialog = new ReviewProposalForm();
            Map<String,String> f = form("Review proposal", dialog,
                    new String[]{"Event ID", "Decision (approve/reject)", "Remarks"},
                    dialog.eventId, dialog.decisionApproveReject, dialog.remarks);
            if(f!=null) actions.reviewEvent(f.get("Event ID"),decision(f.get("Decision (approve/reject)")),f.get("Remarks"));
        });
        action(page.cancelEventButton, ()->{
            CancelEventForm dialog = new CancelEventForm();
            Map<String,String> f = form("Cancel event", dialog,
                    new String[]{"Event ID", "Reason"},
                    dialog.eventId, dialog.reason);
            if(f!=null) actions.cancelEvent(f.get("Event ID"),f.get("Reason"));
        });
        return page;
    }

    private JPanel accounts() {
        AccountsPage page = new AccountsPage();
        JTable users=table(page.records1,service.all("user"),"name","email","role","roleId","active");
        action(page.manageSelectedAccountButton, ()->{
            int row=users.getSelectedRow();
            if(row<0) throw new IllegalArgumentException("Select a user in the table first");
            String id = users.getModel().getValueAt(users.convertRowIndexToModel(row), 0).toString();
            Record user=service.get("user",id);
            ManageAccountPanel form = new ManageAccountPanel();
            form.accountId.setText(id);
            JTextField name = form.name;
            name.setText(user.get("name"));
            JTextField email = form.email;
            email.setText(user.get("email"));
            JTextField roleId = form.roleId;
            roleId.setText(user.get("roleId"));
            Role originalRole = Role.valueOf(user.get("role"));
            JComboBox<Role> roles=form.roles;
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
            JCheckBox active = form.active;
            active.setSelected(user.get("active").equals("true"));
            JButton reset = form.reset;
            reset.addActionListener(e -> resetPassword(SwingUtilities.getWindowAncestor(form), user));
            if (Theme.confirm(window, "Manage Selected Account", form)) {
                actions.account(id, name.getText(), email.getText(), (Role) roles.getSelectedItem(),
                        roleId.getText(), active.isSelected());
                message("Account updated.");
            }
        });
        return page;
    }


    private void resetPassword(Window parent, Record user) {
        ResetPanel form = new ResetPanel();
        form.account.setText(user.get("name") + " (" + user.get("email") + ")");
        JPasswordField newPassword = form.newPassword;
        JPasswordField confirmPassword = form.confirmNewPassword;
        if (!Theme.confirm(parent, "Reset Password", form)) return;

        try {
            new AuthenticationService(service).resetPassword(user.id(), newPassword.getPassword(),
                    confirmPassword.getPassword());
            Theme.alert(parent, "Success", "Password reset.", Theme.SUCCESS);
        } catch (Exception e) {
            Theme.alert(parent, "Password reset failed", e.getMessage(), Theme.RED);
        }
    }

    private JPanel categories() {
        CategoriesPage page = new CategoriesPage();
        table(page.records1,service.all("category"),"name","active");
        action(page.addCategoryButton, ()->{
            CategoryForm dialog = new CategoryForm();
            Map<String,String> f = form("Category", dialog,
                    new String[]{"Name"},
                    dialog.name);
            if(f!=null) actions.category(f.get("Name"));
        });
        return page;
    }

    private JPanel policies() {
        PoliciesPage page = new PoliciesPage();
        table(page.records1,service.all("policy"),"name","capacity","refundHours");
        action(page.addPolicyButton, ()->{
            CapacityAndRefundPolicyForm dialog = new CapacityAndRefundPolicyForm();
            Map<String,String> f = form("Capacity and refund policy", dialog,
                    new String[]{"Name", "Maximum capacity", "Refund hours before event"},
                    dialog.name, dialog.maximumCapacity, dialog.refundHoursBeforeEvent);
            if(f!=null) actions.policy(f.get("Name"),f.get("Maximum capacity"),f.get("Refund hours before event"));
        });
        return page;
    }

    private JPanel trends() {
        TrendsPage page = new TrendsPage();
        List<Record> events=service.all("event");
        table(page.records1,events,"title","start","status","capacity");
        for(Record event:events) {
            int attended=0;
            for(Record registration:service.all("registration"))
                if(registration.get("event").equals(event.id()) && registration.get("attended").equals("true")) attended++;
            summary(page.summaries,event.get("title"),"Status: "+event.get("status")
                    +"   •   Registered: "+service.activeRegistrations(event.id())
                    +"   •   Attended: "+attended);
        }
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
