package app;

import eventmanager.EventManagerDashboard;
import eventorganiser.EventOrganiserDashboard;
import financeofficer.FinanceOfficerDashboard;
import login.AuthenticationService;
import participant.ParticipantDashboard;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.LoginPanel;
import ui.Theme;
import venueofficer.VenueOfficerDashboard;
import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** Starts CEVMS, handles navigation, and chooses the signed-in role's dashboard. */
public final class Main {
    private final JFrame window = new JFrame("Campus Event and Venue Management System (CEVMS)");
    private final SharedDataService service;
    private final AuthenticationService auth;
    private JPanel content;
    private JLabel accountLabel;
    private RoleDashboard dashboard;
    private String section = "Overview";

    public Main() throws Exception {
        service = new SharedDataService(Path.of("data", "cevms.txt"));
        auth = new AuthenticationService(service);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Main().start();
            } catch (Exception e) {
                Theme.alert(null, "Startup error", e.getMessage(), Theme.RED);
            }
        });
    }

    private void start() {
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(1360, 860);
        window.setMinimumSize(new Dimension(1060, 680));
        window.setLocationRelativeTo(null);
        login();
        window.setVisible(true);
    }

    private void login() {
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(Theme.NAVY);
        JPanel card = Theme.card();
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(40, 45, 45, 45));
        card.setPreferredSize(new Dimension(560, 470));
        LoginPanel form = new LoginPanel();
        card.add(form);
        JButton signIn = form.signIn();
        signIn.addActionListener(e -> doAction(() -> {
            auth.login(form.email().getText(), form.password().getPassword());
            section = "Overview";
            openDashboard();
        }));
        form.createAccount().addActionListener(e -> doAction(() -> {
            Map<String, String> values = form("Create participant account", "Name", "Email", "Password");
            if (values == null) return;
            auth.signup(values.get("Name"), values.get("Email"),
                    values.get("Password").toCharArray());
            Theme.alert(window, "Account created", "Participant account created. Please sign in.", Theme.SUCCESS);
            login();
        }));
        background.add(card);
        window.setContentPane(background);
        window.getRootPane().setDefaultButton(signIn);
        window.revalidate();
        window.repaint();
    }

    // The saved role chooses one of five separate dashboard classes.
    private void openDashboard() {
        // A different dashboard class is created for each account role.
        switch (service.current().role()) {
            case EVENT_MANAGER:
                dashboard = new EventManagerDashboard(service, window, this::showSection);
                break;
            case EVENT_ORGANISER:
                dashboard = new EventOrganiserDashboard(service, window, this::showSection);
                break;
            case PARTICIPANT:
                dashboard = new ParticipantDashboard(service, window, this::showSection);
                break;
            case VENUE_OFFICER:
                dashboard = new VenueOfficerDashboard(service, window, this::showSection);
                break;
            case FINANCE_OFFICER:
                dashboard = new FinanceOfficerDashboard(service, window, this::showSection);
                break;
            default:
                throw new IllegalStateException("Unknown account role");
        }

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.PALE);
        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(Theme.NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 24, 15, 24));
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("APU  /  Campus Event and Venue Management System");
        title.setFont(Theme.font(20, true));
        title.setForeground(Color.WHITE);
        titles.add(title);
        accountLabel = new JLabel();
        accountLabel.setFont(Theme.font(14, false));
        accountLabel.setForeground(new Color(222, 231, 244));
        titles.add(accountLabel);
        header.add(titles, BorderLayout.WEST);
        JButton logout = Theme.secondaryButton("Sign out");
        logout.addActionListener(e -> {
            service.logout();
            login();
        });
        header.add(logout, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 5));
        menu.setBackground(Theme.NAVY);
        menu.setBorder(BorderFactory.createEmptyBorder(16, 10, 16, 10));
        for (String item : service.current().sections()) {
            JButton button = Theme.navButton(item);
            button.setSelected(item.equals(section));
            button.setPreferredSize(new Dimension(220, 48));
            button.addActionListener(e -> {
                section = item;
                showSection();
                for (Component component : menu.getComponents()) {
                    JButton choice=(JButton)component;
                    choice.setSelected(choice==button);
                }
            });
            menu.add(button);
        }
        JScrollPane menuScroll = new JScrollPane(menu);
        menuScroll.setBorder(null);
        menuScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menuScroll.setPreferredSize(new Dimension(245, 0));
        root.add(menuScroll, BorderLayout.WEST);

        content = new JPanel(new BorderLayout());
        content.setBackground(Theme.PALE);
        content.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        root.add(content, BorderLayout.CENTER);
        window.setContentPane(root);
        window.revalidate();
        window.repaint();
        showSection();
    }

    private void showSection() {
        accountLabel.setText(service.current().name() + "  ·  "
                + service.current().role().label() + "  ·  Account " + service.current().id()
                + "  ·  Role " + service.current().data().get("roleId"));
        content.removeAll();
        try {
            content.add(dashboard.show(section), BorderLayout.CENTER);
        } catch (Exception e) {
            Theme.alert(window, "Cannot show page", e.getMessage(), Theme.RED);
        }
        content.revalidate();
        content.repaint();
    }

    // A button action can perform a task that might fail validation or file I/O.
    private interface Task { void run() throws Exception; }

    private void doAction(Task task) {
        try {
            task.run();
        } catch (Exception e) {
            Theme.alert(window, "Action could not be completed", e.getMessage(), Theme.RED);
        }
    }

    private Map<String, String> form(String title, String... labels) {
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        Map<String, JTextField> fields = new LinkedHashMap<>();
        for (String label : labels) {
            fieldsPanel.add(Theme.label(label));
            fieldsPanel.add(Box.createVerticalStrut(6));
            JTextField input = label.equals("Password") ? Theme.passwordField() : Theme.field();
            fields.put(label, input);
            fieldsPanel.add(input);
            fieldsPanel.add(Box.createVerticalStrut(14));
        }
        if (!Theme.confirm(window,title,fieldsPanel)) return null;
        Map<String, String> result = new LinkedHashMap<>();
        for (String label : labels) {
            result.put(label, fields.get(label).getText().trim());
        }
        return result;
    }
}
