package app;

import login.AuthenticationService;
import shared.*;
import eventmanager.EventManagerDashboard;
import eventorganiser.EventOrganiserDashboard;
import participant.ParticipantDashboard;
import venueofficer.VenueOfficerDashboard;
import financeofficer.FinanceOfficerDashboard;
import ui.RoleDashboard;
import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import java.util.*;

/** Entry point and navigation. Each role owns its own dashboard class. */
public final class Main {
    private static final Color NAVY=new Color(14,34,73);
    private static final Color RED=new Color(185,33,55);
    private static final Color PALE=new Color(245,247,251);
    private final JFrame window=new JFrame("Campus Event and Venue Management System (CEVMS)");
    private final SharedDataService service;
    private final AuthenticationService auth;
    private JPanel content;
    private RoleDashboard dashboard;
    private String section="Overview";

    public Main() throws Exception { service=new SharedDataService(Path.of("data","cevms.txt")); auth=new AuthenticationService(service); }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            try { new Main().start(); }
            catch(Exception e) { JOptionPane.showMessageDialog(null,e.getMessage(),"Startup error",JOptionPane.ERROR_MESSAGE); }
        });
    }
    private void start() {
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(1200,760);
        window.setMinimumSize(new Dimension(950,600));
        window.setLocationRelativeTo(null);
        login(); window.setVisible(true);
    }
    private JButton button(String label) {
        JButton b=new JButton(label); b.setOpaque(true); b.setBackground(RED);
        b.setForeground(Color.WHITE); b.setFont(new Font("SansSerif",Font.BOLD,13));
        b.setFocusPainted(false); return b;
    }
    // The common sign-in screen is shown before any role dashboard.
    private void login() {
        JPanel outer=new JPanel(new GridBagLayout()); outer.setBackground(NAVY);
        JPanel box=new JPanel(new GridLayout(0,1,8,8)); box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createEmptyBorder(35,45,35,45));
        JLabel heading=new JLabel("APU  |  CEVMS");
        heading.setFont(new Font("SansSerif",Font.BOLD,25));
        heading.setForeground(NAVY); box.add(heading);
        box.add(new JLabel("Campus Event and Venue Management System"));
        box.add(new JLabel("Email")); JTextField email=new JTextField(28); box.add(email);
        box.add(new JLabel("Password")); JPasswordField password=new JPasswordField(); box.add(password);
        JButton sign=button("Sign in"); box.add(sign);
        sign.addActionListener(e->doAction(()->{
            auth.login(email.getText(),password.getPassword());
            section="Overview"; openDashboard();
        }));
        JButton create=button(service.needsFirstManager()?"Create first Event Manager":"Create participant account");
        box.add(create);
        create.addActionListener(e->doAction(()->{
            Map<String,String> values=form("Create account","Name","Email","Password");
            if(values==null) return;
            char[] pass=values.get("Password").toCharArray();
            if(service.needsFirstManager()) auth.createUser(values.get("Name"),values.get("Email"),pass,Role.EVENT_MANAGER);
            else auth.signup(values.get("Name"),values.get("Email"),pass);
            JOptionPane.showMessageDialog(window,"Account created. Please sign in."); login();
        }));
        outer.add(box); window.setContentPane(outer); window.revalidate();
    }
    // Select the matching role dashboard using the signed-in account's role.
    private void openDashboard() {
        dashboard=switch(service.current().role()) {
            case EVENT_MANAGER -> new EventManagerDashboard(service,window,this::showSection);
            case EVENT_ORGANISER -> new EventOrganiserDashboard(service,window,this::showSection);
            case PARTICIPANT -> new ParticipantDashboard(service,window,this::showSection);
            case VENUE_OFFICER -> new VenueOfficerDashboard(service,window,this::showSection);
            case FINANCE_OFFICER -> new FinanceOfficerDashboard(service,window,this::showSection);
        };
        JPanel root=new JPanel(new BorderLayout()); root.setBackground(PALE);
        JPanel top=new JPanel(new BorderLayout()); top.setBackground(NAVY);
        top.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        JLabel title=new JLabel("APU   Campus Event and Venue Management System (CEVMS)   /   "+service.current().role().label());
        title.setForeground(Color.WHITE); title.setFont(new Font("SansSerif",Font.BOLD,18));
        top.add(title,BorderLayout.WEST);
        JButton logout=button("Logout");
        logout.addActionListener(e->{ service.logout(); login(); });
        top.add(logout,BorderLayout.EAST); root.add(top,BorderLayout.NORTH);
        JPanel menu=new JPanel(new GridLayout(0,1,2,4)); menu.setBackground(NAVY);
        menu.setBorder(BorderFactory.createEmptyBorder(12,8,12,8));
        menu.setPreferredSize(new Dimension(205,0));
        for(String item:service.current().sections()) {
            JButton b=new JButton(item); b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setBackground(NAVY); b.setForeground(Color.WHITE);
            b.setBorder(BorderFactory.createEmptyBorder(11,12,11,12));
            b.addActionListener(e->{ section=item; showSection(); }); menu.add(b);
        }
        root.add(menu,BorderLayout.WEST);
        content=new JPanel(new BorderLayout()); content.setBackground(PALE);
        content.setBorder(BorderFactory.createEmptyBorder(18,20,18,20));
        root.add(content,BorderLayout.CENTER);
        window.setContentPane(root); window.revalidate(); showSection();
    }
    private void showSection() {
        content.removeAll();
        try { content.add(dashboard.show(section),BorderLayout.CENTER); }
        catch(Exception e) { JOptionPane.showMessageDialog(window,e.getMessage(),"Cannot show page",JOptionPane.ERROR_MESSAGE); }
        content.revalidate(); content.repaint();
    }
    @FunctionalInterface private interface Task { void run() throws Exception; }
    private void doAction(Task task) {
        try { task.run(); }
        catch(Exception e) { JOptionPane.showMessageDialog(window,e.getMessage(),"Action could not be completed",JOptionPane.ERROR_MESSAGE); }
    }
    private Map<String,String> form(String title,String... labels) {
        JPanel panel=new JPanel(new GridLayout(0,2,8,8));
        Map<String,JTextField> fields=new LinkedHashMap<>();
        for(String label:labels) {
            panel.add(new JLabel(label)); JTextField input=new JTextField(28);
            fields.put(label,input); panel.add(input);
        }
        if(JOptionPane.showConfirmDialog(window,panel,title,JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)!=JOptionPane.OK_OPTION) return null;
        Map<String,String> result=new LinkedHashMap<>();
        fields.forEach((key,input)->result.put(key,input.getText().trim()));
        return result;
    }
}
