package app;

import eventmanager.EventManagerDashboard;
import eventorganiser.EventOrganiserDashboard;
import financeofficer.FinanceOfficerDashboard;
import login.AuthenticationService;
import participant.ParticipantDashboard;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.LoginPanel;
import ui.Dialogs;
import venueofficer.VenueOfficerDashboard;
import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Files;

/** Starts CEVMS, handles navigation, and chooses the signed-in role's dashboard. */
public final class Main implements ui.Navigation {
    private final MainWindow window = new MainWindow();
    private final SharedDataService service;
    private final AuthenticationService auth;
    private JPanel content;
    private JLabel accountLabel;
    private RoleDashboard dashboard;

    public Main() throws Exception {
        Path file = Path.of("data", "cevms.txt");
        if (Files.notExists(file)) {
            String password = JOptionPane.showInputDialog(window,
                    "Set a local demo password for the five starter accounts (8+ characters).");
            if (password == null || password.length() < 8) {
                throw new IllegalArgumentException("Setup requires at least 8 characters.");
            }
            shared.TextStore starter = new shared.TextStore(Path.of("data", "starter.txt"));
            for (shared.Record user : starter.all("user")) {
                user.set("password", password);
            }
            starter.saveAs(file);
        }
        service = new SharedDataService(file);
        auth = new AuthenticationService(service);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main().start();
                } catch (Exception e) {
                    Dialogs.alert(null, "Startup error", e.getMessage());
                }
            }
        });
    }

    private void start() {
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setMinimumSize(new Dimension(1060, 680));
        window.setLocationRelativeTo(null);
        login();
        window.setVisible(true);
    }

    private void login() {
        ui.LoginBackground background = new ui.LoginBackground();
        LoginPanel form = new LoginPanel();
        background.card.add(form);
        JButton signIn = form.signIn();
        form.application = this;
        window.screen.removeAll();
        window.screen.add(background);
        window.getRootPane().setDefaultButton(signIn);
        window.revalidate();
        window.repaint();
    }

    // The saved role chooses one of five separate dashboard classes.
    private void openDashboard() {
        // A different dashboard class is created for each account role.
        switch (service.current().role()) {
            case EVENT_MANAGER:
                dashboard = new EventManagerDashboard(service, window, this);
                break;
            case EVENT_ORGANISER:
                dashboard = new EventOrganiserDashboard(service, window, this);
                break;
            case PARTICIPANT:
                dashboard = new ParticipantDashboard(service, window, this);
                break;
            case VENUE_OFFICER:
                dashboard = new VenueOfficerDashboard(service, window, this);
                break;
            case FINANCE_OFFICER:
                dashboard = new FinanceOfficerDashboard(service, window, this);
                break;
            default:
                throw new IllegalStateException("Unknown account role");
        }

        DashboardPanel root = new DashboardPanel();
        accountLabel = root.accountLabel;
        root.application = this;
        root.menuScroll.setViewportView(dashboard.sidebar());
        content = root.content;
        window.screen.removeAll();
        window.screen.add(root);
        window.revalidate();
        window.repaint();
        showSection();
    }

    public void showSection() {
        accountLabel.setText(service.current().name() + "  ·  "
                + service.current().role().label() + "  ·  Account " + service.current().id()
                + "  ·  Role " + service.current().data().get("roleId"));
        content.removeAll();
        try {
            content.add(dashboard.show(dashboard.selectedSection()), BorderLayout.CENTER);
        } catch (Exception e) {
            Dialogs.alert(window, "Cannot show page", e.getMessage());
        }
        content.revalidate();
        content.repaint();
    }

    public void signIn(LoginPanel form) {
        try {
            auth.login(form.email().getText(), form.password().getPassword());
            openDashboard();
        } catch (Exception e) {
            Dialogs.alert(window, "Action could not be completed", e.getMessage());
        }
    }

    public void createAccount() {
        login.SignupPanel signup = new login.SignupPanel();
        if (!Dialogs.confirm(window, "Create participant account", signup)) return;
        try {
            auth.signup(signup.name.getText(), signup.email.getText(), signup.password.getPassword());
            Dialogs.alert(window, "Account created", "Participant account created. Please sign in.");
            login();
        } catch (Exception e) {
            Dialogs.alert(window, "Action could not be completed", e.getMessage());
        }
    }

    void logout() {
        service.logout();
        login();
    }
}
