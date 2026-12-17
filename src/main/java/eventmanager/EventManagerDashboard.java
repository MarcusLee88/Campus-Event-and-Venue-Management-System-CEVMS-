package eventmanager;

import login.AuthenticationService;
import shared.Record;
import shared.Role;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Dialogs;
import javax.swing.*;
import java.awt.GridLayout;
import java.awt.Window;
import java.util.*;

/** Event Manager's own dashboard and actions. */
public final class EventManagerDashboard extends RoleDashboard {
    private final EventManagerService actions;

    public EventManagerDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        super(service, window, application);
        actions = new EventManagerService(service);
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
            service.all("event").size(),
            count("event", "status", "submitted"),
            count("event", "status", "open"),
            count("registration", "attended", "true")
        };
    }
    @Override
    protected JPanel render(String section) {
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
        table(page.records1, service.all("event"),
                new String[]{"title", "organiser", "start", "status", "remarks", "venue"});
        page.dashboard = this;
        return page;
    }

    private JPanel accounts() {
        AccountsPage page = new AccountsPage();
        JTable users = table(page.records1, service.all("user"),
                new String[]{"name", "email", "role", "roleId", "active"});
        page.dashboard = this;
        return page;
    }

    void resetPassword(Window parent, Record user) {
        ResetPanel form = new ResetPanel();
        form.account.setText(user.get("name") + " (" + user.get("email") + ")");
        JPasswordField newPassword = form.newPassword;
        JPasswordField confirmPassword = form.confirmNewPassword;
        if (!Dialogs.confirm(parent, "Reset Password", form)) return;

        try {
            new AuthenticationService(service).resetPassword(user.id(), newPassword.getPassword(),
                    confirmPassword.getPassword());
            Dialogs.alert(parent, "Success", "Password reset.");
        } catch (Exception e) {
            Dialogs.alert(parent, "Password reset failed", e.getMessage());
        }
    }

    private JPanel categories() {
        CategoriesPage page = new CategoriesPage();
        table(page.records1, service.all("category"), new String[]{"name", "active"});
        page.dashboard = this;
        return page;
    }

    private JPanel policies() {
        PoliciesPage page = new PoliciesPage();
        table(page.records1, service.all("policy"), new String[]{"name", "capacity", "refundHours"});
        page.dashboard = this;
        return page;
    }

    private JPanel trends() {
        TrendsPage page = new TrendsPage();
        List<Record> events = service.all("event");
        table(page.records1, events, new String[]{"title", "start", "status", "capacity"});
        for (Record event:events) {
            int attended = 0;
            for (Record registration:service.all("registration"))
                if (registration.get("event").equals(event.id()) && registration.get("attended").equals("true")) attended++;
            summary(page.summaries, event.get("title"), "Status: "+event.get("status")
                    +"   •   Registered: "+service.activeRegistrations(event.id())
                    +"   •   Attended: "+attended);
        }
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

    void approveReject() throws Exception {
        ReviewProposalForm dialog = new ReviewProposalForm();
        if (!confirmForm("Review proposal", dialog, 3)) return;
        String eventId = dialog.eventId.getText().trim();
        String decisionApproveReject = dialog.decisionApproveReject.getSelectedItem().toString();
        String remarks = dialog.remarks.getText().trim();
        actions.reviewEvent(eventId, decision(decisionApproveReject), remarks);
    }

    void cancelEvent() throws Exception {
        CancelEventForm dialog = new CancelEventForm();
        if (!confirmForm("Cancel event", dialog, 2)) return;
        String eventId = dialog.eventId.getText().trim();
        String reason = dialog.reason.getText().trim();
        actions.cancelEvent(eventId, reason);
    }

    void manageSelectedAccount(JTable users) throws Exception {
        int row = users.getSelectedRow();
        if (row<0) throw new IllegalArgumentException("Select a user in the table first");
        String id = users.getModel().getValueAt(users.convertRowIndexToModel(row), 0).toString();
        Record user = service.get("user", id);
        ManageAccountPanel form = new ManageAccountPanel();
        form.accountId.setText(id);
        JTextField name = form.name;
        name.setText(user.get("name"));
        JTextField email = form.email;
        email.setText(user.get("email"));
        JTextField roleId = form.roleId;
        roleId.setText(user.get("roleId"));
        Role originalRole = Role.valueOf(user.get("role"));
        JComboBox<String> roles = form.roles;
        roles.setSelectedItem(originalRole.label());
        form.originalRole = originalRole.label();
        form.originalId = user.get("roleId");
        form.dashboard = this;
        form.user = user;
        JCheckBox active = form.active;
        active.setSelected(user.get("active").equals("true"));
        if (Dialogs.confirm(window, "Manage Selected Account", form)) {
            actions.account(id, name.getText(), email.getText(), Role.fromLabel((String) roles.getSelectedItem()),
                    roleId.getText(), active.isSelected());
            message("Account updated.");
        }
    }

    void addCategory() throws Exception {
        CategoryForm dialog = new CategoryForm();
        if (!confirmForm("Category", dialog, 1)) return;
        String name = dialog.name.getText().trim();
        actions.category(name);
    }

    void addPolicy() throws Exception {
        CapacityAndRefundPolicyForm dialog = new CapacityAndRefundPolicyForm();
        if (!confirmForm("Capacity and refund policy", dialog, 3)) return;
        String name = dialog.name.getText().trim();
        String maximumCapacity = dialog.maximumCapacity.getText().trim();
        String refundHoursBeforeEvent = dialog.refundHoursBeforeEvent.getText().trim();
        actions.policy(name, maximumCapacity, refundHoursBeforeEvent);
    }
}
