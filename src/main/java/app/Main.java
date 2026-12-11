package app;

import eventmanager.EventManagerDashboard;
import eventorganiser.EventOrganiserDashboard;
import financeofficer.FinanceOfficerDashboard;
import login.AuthenticationService;
import participant.ParticipantDashboard;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Theme;
import venueofficer.VenueOfficerDashboard;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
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
                JOptionPane.showMessageDialog(null, e.getMessage(), "Startup error",
                        JOptionPane.ERROR_MESSAGE);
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
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(34, 42, 34, 42));
        card.setPreferredSize(new Dimension(560, 470));

        JLabel brand = new JLabel("APU  /  CEVMS");
        brand.setFont(Theme.font(30, true));
        brand.setForeground(Theme.NAVY);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(brand);
        card.add(Box.createVerticalStrut(8));
        JLabel subtitle = new JLabel("Campus Event and Venue Management System");
        subtitle.setFont(Theme.font(15, false));
        subtitle.setForeground(Theme.TEXT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(subtitle);
        card.add(Box.createVerticalStrut(25));

        card.add(Theme.label("Email"));
        card.add(Box.createVerticalStrut(7));
        JTextField email = Theme.field();
        email.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(email);
        card.add(Box.createVerticalStrut(17));
        card.add(Theme.label("Password"));
        card.add(Box.createVerticalStrut(7));
        JPasswordField password = Theme.passwordField();
        password.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(password);
        card.add(Box.createVerticalStrut(25));

        JButton signIn = Theme.button("Sign in");
        signIn.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(signIn);
        signIn.addActionListener(e -> doAction(() -> {
            auth.login(email.getText(), password.getPassword());
            section = "Overview";
            openDashboard();
        }));
        card.add(Box.createVerticalStrut(10));
        JButton create = Theme.button("Create participant account");
        create.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(create);
        create.addActionListener(e -> doAction(() -> {
            Map<String, String> values = form("Create participant account", "Name", "Email", "Password");
            if (values == null) return;
            auth.signup(values.get("Name"), values.get("Email"),
                    values.get("Password").toCharArray());
            JOptionPane.showMessageDialog(window, "Participant account created. Please sign in.");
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
        dashboard = switch (service.current().role()) {
            case EVENT_MANAGER -> new EventManagerDashboard(service, window, this::showSection);
            case EVENT_ORGANISER -> new EventOrganiserDashboard(service, window, this::showSection);
            case PARTICIPANT -> new ParticipantDashboard(service, window, this::showSection);
            case VENUE_OFFICER -> new VenueOfficerDashboard(service, window, this::showSection);
            case FINANCE_OFFICER -> new FinanceOfficerDashboard(service, window, this::showSection);
        };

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
        JLabel role = new JLabel(service.current().name() + "  ·  "
                + service.current().role().label() + "  ·  Account " + service.current().id()
                + "  ·  Role " + service.current().data().get("roleId"));
        role.setFont(Theme.font(14, false));
        role.setForeground(new Color(222, 231, 244));
        titles.add(role);
        header.add(titles, BorderLayout.WEST);
        JButton logout = Theme.button("Sign out");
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
            JButton button = new JButton(item);
            button.setUI(new BasicButtonUI());
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setFont(Theme.font(14, true));
            button.setForeground(Color.WHITE);
            button.setBackground(item.equals(section) ? Theme.RED : Theme.NAVY);
            button.setOpaque(true);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(13, 15, 13, 15));
            button.setPreferredSize(new Dimension(220, 48));
            button.addActionListener(e -> {
                section = item;
                showSection();
                for (Component component : menu.getComponents()) {
                    component.setBackground(component == button ? Theme.RED : Theme.NAVY);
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
        content.removeAll();
        try {
            content.add(dashboard.show(section), BorderLayout.CENTER);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(window, e.getMessage(), "Cannot show page",
                    JOptionPane.ERROR_MESSAGE);
        }
        content.revalidate();
        content.repaint();
    }

    @FunctionalInterface private interface Task { void run() throws Exception; }

    private void doAction(Task task) {
        try {
            task.run();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(window, e.getMessage(),
                    "Action could not be completed", JOptionPane.ERROR_MESSAGE);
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
        int choice = JOptionPane.showConfirmDialog(window, fieldsPanel, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) return null;
        Map<String, String> result = new LinkedHashMap<>();
        fields.forEach((key, input) -> result.put(key, input.getText().trim()));
        return result;
    }
}
