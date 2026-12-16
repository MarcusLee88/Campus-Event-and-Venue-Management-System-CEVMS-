package tests;

import eventmanager.EventManagerDashboard;
import eventorganiser.EventOrganiserDashboard;
import financeofficer.FinanceOfficerDashboard;
import participant.ParticipantDashboard;
import shared.Account;
import shared.Record;
import shared.Role;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.LoginPanel;
import ui.Theme;
import venueofficer.VenueOfficerDashboard;
import javax.swing.*;
import java.awt.Component;
import java.awt.Container;
import java.nio.file.Files;
import java.util.List;

/** Checks that long table values and button labels have enough display space. */
public final class UiLayoutTest {
    private static final class TestData extends SharedDataService {
        TestData() throws Exception { super(Files.createTempFile("cevms-ui-", ".txt")); }
        void useRole(Role role) {
            setCurrent(Account.from(new Record("user", "US00").set("name", "Test User")
                    .set("role", role.name()).set("active", true)));
        }
    }

    private static final class Page extends RoleDashboard {
        Page(SharedDataService data) { super(data, null, () -> { }); }
        @Override public JPanel sidebar() { return new JPanel(); }
        @Override protected JPanel render(String section) { return new JPanel(); }
        @Override protected int[] summaryCounts() { return new int[0]; }
        JTable makeTable(JPanel panel, Record row) {
            JTable table = new JTable();
            panel.add(new JScrollPane(table));
            return table(table, List.of(row), "description");
        }
    }

    public static void main(String[] args) throws Exception {
        System.setProperty("java.awt.headless", "true");
        String longText = "A long event description must wrap across more than one line "
                + "so participants can read all details without hidden or cut-off text.";
        Record row = new Record("event", "EV00").set("description", longText);
        Page page = new Page(new SharedDataService(Files.createTempFile("cevms-ui-", ".txt")));
        JTable table = page.makeTable(new JPanel(), row);
        if (table.getRowHeight(0) <= 34) {
            throw new AssertionError("Long table text did not gain enough row height");
        }
        JButton button = Theme.button("Submit payment reference");
        int textWidth = button.getFontMetrics(button.getFont()).stringWidth(button.getText());
        if (button.getPreferredSize().width <= textWidth + 24) {
            throw new AssertionError("Button label may be clipped");
        }
        LoginPanel login = new LoginPanel();
        login.setSize(login.getPreferredSize());
        login.doLayout();
        JButton signupLink = login.createAccount();
        if (!"Create Participant Account".equals(signupLink.getText())) {
            throw new AssertionError("Incorrect account link text");
        }
        if (signupLink.isContentAreaFilled() || signupLink.getPreferredSize().width <=
                signupLink.getFontMetrics(signupLink.getFont()).stringWidth(signupLink.getText())) {
            throw new AssertionError("Sign-up link should be unfilled and fully readable");
        }
        for (Component component : login.getComponents()) {
            int centre = component.getX() + component.getWidth() / 2;
            if (Math.abs(centre - login.getWidth() / 2) > 1) {
                throw new AssertionError("Login control is off centre: " + component);
            }
        }
        // Every role page should render and size its action buttons for their labels.
        TestData data = new TestData();
        for (Role role : Role.values()) {
            data.useRole(role);
            RoleDashboard dashboard;
            switch (role) {
                case EVENT_MANAGER: dashboard = new EventManagerDashboard(data, null, () -> { }); break;
                case EVENT_ORGANISER: dashboard = new EventOrganiserDashboard(data, null, () -> { }); break;
                case PARTICIPANT: dashboard = new ParticipantDashboard(data, null, () -> { }); break;
                case VENUE_OFFICER: dashboard = new VenueOfficerDashboard(data, null, () -> { }); break;
                case FINANCE_OFFICER: dashboard = new FinanceOfficerDashboard(data, null, () -> { }); break;
                default: throw new AssertionError("Unknown role");
            }
            List<String> sections = List.of(data.current().sections());
            if (!sections.contains("Profile")) {
                throw new AssertionError("Profile is missing from the " + role.label() + " menu");
            }
            JPanel menu = dashboard.sidebar();
            for (int i = 0; i < sections.size(); i++) {
                JButton nav = (JButton) menu.getComponent(i);
                nav.doClick(0);
                if (!nav.isSelected() || !dashboard.selectedSection().equals(sections.get(i))) {
                    throw new AssertionError("Wrong page for " + sections.get(i));
                }
                checkButtons(dashboard.show(dashboard.selectedSection()));
            }
        }
        System.out.println("UI text layout checks passed");
    }

    private static void checkButtons(Component component) {
        if (component instanceof JButton) {
            JButton button = (JButton) component;
            if (button.getText() != null && !button.getText().isBlank()) {
                int width = button.getFontMetrics(button.getFont()).stringWidth(button.getText());
                if (button.getPreferredSize().width <= width + 24) {
                    throw new AssertionError("Button label may be clipped: " + button.getText());
                }
            }
        }
        if (component instanceof Container) {
            Container container = (Container) component;
            for (Component child : container.getComponents()) checkButtons(child);
        }
    }
}
