package ui;

import login.AuthenticationService;
import shared.Record;
import shared.SharedDataService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** Shared Swing controls. Each role class supplies its own pages and actions. */
public abstract class RoleDashboard implements java.awt.event.ActionListener {
    protected final SharedDataService service;
    protected final JFrame window;
    private final ui.Navigation application;

    protected RoleDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        this.service = service;
        this.window = window;
        this.application = application;
    }

    public final JComponent show(String section) {
        JPanel page;
        if (section.equals("Profile")) page = profile();
        else page = render(section);
        JScrollPane scroll = new JScrollPane(page);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        return scroll;
    }

    protected abstract JPanel render(String section);

    // The form supplies the four editable cards. Only their numbers change on refresh.
    protected void stats(JLabel[] numbers) {
        int[] counts = summaryCounts();
        for (int i = 0; i < numbers.length; i++) numbers[i].setText(String.valueOf(counts[i]));
    }

    protected abstract int[] summaryCounts();

    protected int count(String type, String field, String value) {
        int total = 0;
        for (Record row:service.all(type)) if (row.get(field).equals(value)) total++;
        return total;
    }

    // Design supplies the column titles. The service supplies the saved values.
    protected JTable table(JTable table, List<Record> rows, String[] fields) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Record record : rows) {
            Object[] cells = new Object[fields.length + 1];
            cells[0] = record.id();
            for (int i = 0; i < fields.length; i++) cells[i + 1] = record.get(fields[i]);
            model.addRow(cells);
        }
        // Let the scroll pane show wide values without changing Swing's default table style.
        FontMetrics metrics = table.getFontMetrics(table.getFont());
        for (int column = 0; column < model.getColumnCount(); column++) {
            int width = Math.max(100, metrics.stringWidth(model.getColumnName(column)) + 24);
            for (int row = 0; row < model.getRowCount(); row++) {
                String value = String.valueOf(model.getValueAt(row, column));
                width = Math.max(width, metrics.stringWidth(value) + 24);
            }
            table.getColumnModel().getColumn(column).setPreferredWidth(width);
        }
        return table;
    }

    /** Card used by the manager, venue, and finance summary pages. */
    protected void summary(JPanel page, String title, String detail) {
        SummaryPanel summary = new SummaryPanel();
        summary.heading.setText(title);
        summary.detail.setText(detail);
        page.add(summary);
    }

    public abstract JPanel sidebar();

    // Keep navigation independent of captions edited in Design.
    private String selectedSection = "Overview";

    public String selectedSection() {
        return selectedSection;
    }

    private JButton[] menuButtons;

    protected void connectMenu(JButton[] buttons) {
        menuButtons = buttons;
        String[] sections = service.current().sections();
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setActionCommand(sections[i]);
            buttons[i].setSelected(sections[i].equals(selectedSection));
            buttons[i].addActionListener(this);
        }
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent event) {
        selectedSection = event.getActionCommand();
        for (JButton button : menuButtons) {
            button.setSelected(button == event.getSource());
        }
        refreshPage();
    }

    public void refreshPage() {
        application.showSection();
    }

    public void error(Exception e) {
        Dialogs.alert(window, "Action could not be completed", e.getMessage());
    }

    protected void message(String text) {
        Dialogs.alert(window, "Success", text);
    }

    protected String ask(String label) {
        IdPanel panel = new IdPanel();
        panel.prompt.setText(label);
        if (!Dialogs.confirm(window, label, panel)) return null;
        return panel.value.getText().trim();
    }

    protected boolean confirmForm(String title, JPanel panel, int fieldCount) {
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setPreferredSize(new Dimension(550, Math.min(510, fieldCount * 72 + 20)));
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        return Dialogs.confirm(window, title, scroll);
    }

    protected boolean decision(String text) {
        if (text.equalsIgnoreCase("approve")) return true;
        if (text.equalsIgnoreCase("reject")) return false;
        throw new IllegalArgumentException("Decision must be approve or reject");
    }

    protected List<Record> filter(List<Record> rows, String field, String value) {
        List<Record> result = new ArrayList<>();
        for (Record row : rows) if (row.get(field).equals(value)) result.add(row);
        return result;
    }

    protected List<Record> mine(List<Record> rows, String field) {
        return filter(rows, field, service.current().id());
    }
    private JPanel profile() {
        ProfilePage page = new ProfilePage();
        table(page.records1, List.of(service.current().data()),
                new String[]{"name", "email", "phone", "role", "roleId"});
        page.dashboard = this;

        return page;
    }

    void editName() throws Exception {
        AuthenticationService auth = new AuthenticationService(service);
        NamePanel panel = new NamePanel();
        JTextField name = panel.name;
        name.setText(service.current().data().get("name"));
        if (Dialogs.confirm(window, "Edit name", panel)) {
            auth.changeName(name.getText());
            message("Name updated.");
        }
    }

    void editPhoneNumber() throws Exception {
        AuthenticationService auth = new AuthenticationService(service);
        PhonePanel panel = new PhonePanel();
        JTextField phone = panel.phoneNumber;
        phone.setText(service.current().data().get("phone"));
        if (Dialogs.confirm(window, "Edit phone number", panel)) {
            auth.changePhone(phone.getText());
            message("Phone number updated.");
        }
    }

    void changePassword() throws Exception {
        AuthenticationService auth = new AuthenticationService(service);
        PasswordPanel panel = new PasswordPanel();
        JPasswordField currentPassword = panel.currentPassword;
        JPasswordField newPassword = panel.newPassword;
        JPasswordField confirmPassword = panel.confirmNewPassword;
        if (Dialogs.confirm(window, "Change password", panel)) {
            auth.changePassword(currentPassword.getPassword(), newPassword.getPassword(),
                    confirmPassword.getPassword());
            message("Password updated.");
        }
    }
}
