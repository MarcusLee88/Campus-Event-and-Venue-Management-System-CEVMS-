package edu.apu.cevms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;

/** Swing screens only; EventService contains validation and business rules. */
public class Main {
    private static final Color NAVY=new Color(14,34,73), RED=new Color(185,33,55), PALE=new Color(245,247,251);
    private final JFrame window=new JFrame("Campus Event and Venue Management System (CEVMS)");
    private final EventService service;
    private JPanel content;
    private String section="Overview";
    public Main() throws Exception { service=new EventService(Path.of("data","cevms.txt")); }
    public static void main(String[] args) { SwingUtilities.invokeLater(()->{ try { new Main().start(); } catch(Exception e) { JOptionPane.showMessageDialog(null,e.getMessage(),"Startup error",JOptionPane.ERROR_MESSAGE); } }); }
    private void start() { window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); window.setSize(1200,760); window.setMinimumSize(new Dimension(950,600)); window.setLocationRelativeTo(null); login(); window.setVisible(true); }
    private JButton button(String label) { JButton b=new JButton(label); b.setOpaque(true); b.setBackground(RED); b.setForeground(Color.WHITE); b.setFont(new Font("SansSerif",Font.BOLD,13)); b.setFocusPainted(false); return b; }
    private void login() {
        JPanel outer=new JPanel(new GridBagLayout()); outer.setBackground(NAVY);
        JPanel box=new JPanel(new GridLayout(0,1,8,8)); box.setBackground(Color.WHITE); box.setBorder(BorderFactory.createEmptyBorder(35,45,35,45));
        JLabel heading=new JLabel("APU  |  CEVMS"); heading.setFont(new Font("SansSerif",Font.BOLD,25)); heading.setForeground(NAVY); box.add(heading);
        box.add(new JLabel("Campus Event and Venue Management System")); box.add(new JLabel("Email")); JTextField email=new JTextField(28); box.add(email);
        box.add(new JLabel("Password")); JPasswordField password=new JPasswordField(); box.add(password);
        JButton sign=button("Sign in"); box.add(sign); sign.addActionListener(e->doAction(()->{service.login(email.getText(),password.getPassword());section="Overview";dashboard();}));
        JButton create=button(service.needsFirstManager()?"Create first Event Manager":"Create participant account"); box.add(create);
        create.addActionListener(e->doAction(()->{Map<String,String> f=form("Create account","Name","Email","Password");if(f==null)return; if(service.needsFirstManager()) service.createUser(f.get("Name"),f.get("Email"),f.get("Password").toCharArray(),Role.EVENT_MANAGER); else service.signup(f.get("Name"),f.get("Email"),f.get("Password").toCharArray()); message("Account created. Please sign in.");login();}));
        outer.add(box); window.setContentPane(outer); window.revalidate();
    }
    private void dashboard() {
        JPanel root=new JPanel(new BorderLayout()); root.setBackground(PALE);
        JPanel top=new JPanel(new BorderLayout()); top.setBackground(NAVY); top.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        JLabel title=new JLabel("APU   Campus Event and Venue Management System (CEVMS)   /   "+service.current().role().label()); title.setForeground(Color.WHITE); title.setFont(new Font("SansSerif",Font.BOLD,18));top.add(title,BorderLayout.WEST);
        JButton logout=button("Logout"); logout.addActionListener(e->{service.logout();login();});top.add(logout,BorderLayout.EAST);root.add(top,BorderLayout.NORTH);
        JPanel menu=new JPanel(new GridLayout(0,1,2,4));menu.setBackground(NAVY);menu.setBorder(BorderFactory.createEmptyBorder(12,8,12,8));menu.setPreferredSize(new Dimension(205,0));
        for(String item:service.current().sections()) { JButton b=new JButton(item);b.setHorizontalAlignment(SwingConstants.LEFT);b.setBackground(NAVY);b.setForeground(Color.WHITE);b.setBorder(BorderFactory.createEmptyBorder(11,12,11,12));b.addActionListener(e->{section=item;showSection();});menu.add(b); }
        root.add(menu,BorderLayout.WEST);content=new JPanel(new BorderLayout());content.setBackground(PALE);content.setBorder(BorderFactory.createEmptyBorder(18,20,18,20));root.add(content,BorderLayout.CENTER);
        window.setContentPane(root);window.revalidate();showSection();
    }
    private JPanel page(String title) { content.removeAll(); JPanel p=new JPanel();p.setBackground(PALE);p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));JLabel h=new JLabel(title);h.setFont(new Font("SansSerif",Font.BOLD,23));h.setForeground(NAVY);h.setAlignmentX(Component.LEFT_ALIGNMENT);p.add(h);p.add(Box.createVerticalStrut(14));JScrollPane scroll=new JScrollPane(p);scroll.setBorder(null);content.add(scroll,BorderLayout.CENTER);return p; }
    private void showSection() { try { render(); } catch(Exception e) { error(e); } content.revalidate();content.repaint(); }
    private void render() {
        JPanel p=page(section); Role role=service.current().role();
        switch(section) {
            case "Overview" -> overview(p);
            case "Proposals" -> proposals(p);
            case "Accounts" -> accounts(p);
            case "Categories" -> { table(p,service.all("category"),"name","active");action(p,"Add category",()->{Map<String,String> f=form("Category","Name");if(f!=null)service.category(f.get("Name"));}); }
            case "Policies" -> { table(p,service.all("policy"),"name","capacity","refundHours");action(p,"Add policy",()->{Map<String,String> f=form("Capacity and refund policy","Name","Maximum capacity","Refund hours before event");if(f!=null)service.policy(f.get("Name"),f.get("Maximum capacity"),f.get("Refund hours before event"));}); }
            case "Trends" -> trends(p);
            case "My Events" -> myEvents(p);
            case "Venue Requests" -> venueRequests(p);
            case "Registrations" -> organiserRegistrations(p);
            case "Updates & Feedback" -> updates(p);
            case "Find Events" -> findEvents(p);
            case "My Registrations" -> myRegistrations(p);
            case "History & Feedback" -> history(p);
            case "Profile" -> { table(p,List.of(service.current().data()),"name","email","phone","role");action(p,"Edit profile",()->{Map<String,String> f=form("My profile","Name","Phone");if(f!=null)service.profile(f.get("Name"),f.get("Phone"));}); }
            case "Venues" -> venues(p);
            case "Booking Requests" -> bookingRequests(p);
            case "Schedule" -> schedule(p);
            case "Utilisation" -> utilisation(p);
            case "Payments" -> payments(p);
            case "Refunds" -> refunds(p);
            case "Balances" -> balances(p);
            case "Event Fees" -> fees(p);
        }
    }
    private void overview(JPanel p) { note(p,"Welcome, "+service.current().name()+". Signed in as "+service.current().role().label()+".");List<Record> rows=service.all("event"); if(service.current().role()==Role.EVENT_ORGANISER) rows=mine(rows,"organiser"); if(service.current().role()==Role.PARTICIPANT) rows=filter(rows,"status","open");table(p,rows,"title","start","status","capacity","fee","venue"); }
    private void proposals(JPanel p) { table(p,service.all("event"),"title","organiser","start","status","remarks","venue");action(p,"Approve / reject",()->{Map<String,String> f=form("Review proposal","Event ID","Decision (approve/reject)","Remarks");if(f!=null)service.reviewEvent(f.get("Event ID"),decision(f.get("Decision (approve/reject)")),f.get("Remarks"));});action(p,"Cancel event",()->{Map<String,String> f=form("Cancel event","Event ID","Reason");if(f!=null)service.cancelEvent(f.get("Event ID"),f.get("Reason"));}); }
    private void accounts(JPanel p) { table(p,service.all("user"),"name","email","role","active");action(p,"Create organiser / officer account",()->{Map<String,String> f=form("New user","Name","Email","Password","Role (EVENT_ORGANISER/VENUE_OFFICER/FINANCE_OFFICER)");if(f!=null)service.createUser(f.get("Name"),f.get("Email"),f.get("Password").toCharArray(),Role.valueOf(f.get("Role (EVENT_ORGANISER/VENUE_OFFICER/FINANCE_OFFICER)").trim().toUpperCase()));});action(p,"Change role / active status",()->{Map<String,String> f=form("Account","User ID","Role (EVENT_MANAGER/EVENT_ORGANISER/PARTICIPANT/VENUE_OFFICER/FINANCE_OFFICER)","Active (true/false)");if(f!=null)service.account(f.get("User ID"),Role.valueOf(f.get("Role (EVENT_MANAGER/EVENT_ORGANISER/PARTICIPANT/VENUE_OFFICER/FINANCE_OFFICER)").trim().toUpperCase()),Boolean.parseBoolean(f.get("Active (true/false)")));}); }
    private void trends(JPanel p) { List<Record> events=service.all("event");table(p,events,"title","start","status","capacity");note(p,"Event status and attendance totals:");for(Record e:events) { int attended=0; for(Record r:service.all("registration")) if(r.get("event").equals(e.id())&&r.get("attended").equals("true")) attended++; note(p,e.get("title")+"  |  "+e.get("status")+"  |  registered: "+service.activeRegistrations(e.id())+"  |  attended: "+attended); } }
    private String[] eventFields={"title","description","category","policy","start","end","deadline","capacity","fee"};
    private Map<String,String> eventForm() {Map<String,String> f=form("Event (dates: YYYY-MM-DDTHH:MM)","Title","Description","Category ID","Policy ID","Start","End","Registration deadline","Capacity","Fee (MYR)");if(f==null)return null;Map<String,String> result=new HashMap<>();String[] labels={"Title","Description","Category ID","Policy ID","Start","End","Registration deadline","Capacity","Fee (MYR)"};for(int i=0;i<labels.length;i++)result.put(eventFields[i],f.get(labels[i]));return result;}
    private void myEvents(JPanel p) { note(p,"Use the Categories and Policies IDs shown below when creating an event. Times use local Malaysia time.");table(p,mine(service.all("event"),"organiser"),"title","start","end","deadline","status","capacity","fee","venue","remarks");action(p,"Create proposal",()->{Map<String,String> f=eventForm();if(f!=null)service.createEvent(f);});action(p,"Edit draft / rejected",()->{String id=ask("Event ID");if(id!=null){Map<String,String> f=eventForm();if(f!=null)service.editEvent(id,f);}});action(p,"Submit proposal",()->{String id=ask("Event ID");if(id!=null)service.submit(id);});action(p,"Open registration",()->{String id=ask("Event ID");if(id!=null)service.registrationSwitch(id,true);});action(p,"Close registration",()->{String id=ask("Event ID");if(id!=null)service.registrationSwitch(id,false);});note(p,"Categories");table(p,service.all("category"),"name");note(p,"Policies");table(p,service.all("policy"),"name","capacity","refundHours"); }
    private void venueRequests(JPanel p) { table(p,mine(service.all("request"),"organiser"),"event","venue","status","reason");action(p,"Request venue",()->{Map<String,String> f=form("Request venue","Event ID","Venue ID");if(f!=null)service.requestVenue(f.get("Event ID"),f.get("Venue ID"));});note(p,"Available venues");table(p,filter(service.all("venue"),"active","true"),"name","capacity","location","facilities"); }
    private void organiserRegistrations(JPanel p) { List<Record> rows=new ArrayList<>();for(Record r:service.all("registration")) if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) rows.add(r);table(p,rows,"event","participant","status","payment","confirmation","attended");action(p,"Record attendance",()->{Map<String,String> f=form("Attendance","Registration ID","Attended (true/false)");if(f!=null)service.attendance(f.get("Registration ID"),Boolean.parseBoolean(f.get("Attended (true/false)")));}); }
    private void updates(JPanel p) {List<Record> updates=new ArrayList<>(),feedback=new ArrayList<>();for(Record r:service.all("update"))if(service.get("event",r.get("event")).get("organiser").equals(service.current().id()))updates.add(r);for(Record r:service.all("feedback"))if(service.get("event",r.get("event")).get("organiser").equals(service.current().id()))feedback.add(r);note(p,"Updates");table(p,updates,"event","message","date");note(p,"Feedback");table(p,feedback,"event","rating","comment");action(p,"Publish update",()->{Map<String,String> f=form("Event update","Event ID","Message");if(f!=null)service.update(f.get("Event ID"),f.get("Message"));}); }
    private void findEvents(JPanel p) {JTextField date=new JTextField(10),category=new JTextField(25);JCheckBox available=new JCheckBox("Available places only");JPanel filters=new JPanel(new FlowLayout(FlowLayout.LEFT));filters.add(new JLabel("Date (YYYY-MM-DD)"));filters.add(date);filters.add(new JLabel("Category ID"));filters.add(category);filters.add(available);JButton search=button("Search");filters.add(search);p.add(filters);JPanel results=new JPanel();results.setLayout(new BoxLayout(results,BoxLayout.Y_AXIS));p.add(results);search.addActionListener(e->{results.removeAll();List<Record> matches=new ArrayList<>();for(Record ev:service.all("event"))if(ev.get("status").equals("open")&&(date.getText().isBlank()||ev.get("start").startsWith(date.getText().trim()))&&(category.getText().isBlank()||ev.get("category").equals(category.getText().trim()))&&(!available.isSelected()||service.activeRegistrations(ev.id())<ev.number("capacity")))matches.add(ev);table(results,matches,"title","category","start","deadline","capacity","fee","venue");results.revalidate();results.repaint();});search.doClick();action(p,"Register",()->{String id=ask("Event ID");if(id!=null){Record r=service.register(id);message("Registration confirmed. Code: "+r.get("confirmation"));}});note(p,"Categories");table(p,service.all("category"),"name"); }
    private void myRegistrations(JPanel p) {table(p,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");action(p,"Withdraw",()->{String id=ask("Registration ID");if(id!=null)service.withdraw(id);});action(p,"Submit payment reference",()->{Map<String,String> f=form("Payment","Registration ID","Amount","Reference");if(f!=null)service.submitPayment(f.get("Registration ID"),f.get("Amount"),f.get("Reference"));}); }
    private void history(JPanel p) { table(p,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");action(p,"Rate attended event",()->{Map<String,String> f=form("Feedback","Event ID","Rating (1-5)","Comment");if(f!=null)service.feedback(f.get("Event ID"),f.get("Rating (1-5)"),f.get("Comment"));}); }
    private void venues(JPanel p) {table(p,service.all("venue"),"name","capacity","location","facilities","active");action(p,"Add venue",()->venueForm(""));action(p,"Edit / deactivate venue",()->{String id=ask("Venue ID");if(id!=null)venueForm(id);}); }
    private void venueForm(String id) throws Exception {Map<String,String> f=form("Venue","Name","Capacity","Location","Facilities","Active (true/false)");if(f!=null)service.venue(id,f.get("Name"),f.get("Capacity"),f.get("Location"),f.get("Facilities"),Boolean.parseBoolean(f.get("Active (true/false)"))); }
    private void bookingRequests(JPanel p) {table(p,service.all("request"),"event","venue","status","reason");action(p,"Approve / reject request",()->{Map<String,String> f=form("Venue decision","Request ID","Decision (approve/reject)","Reason");if(f!=null)service.reviewVenue(f.get("Request ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));}); }
    private void schedule(JPanel p) {List<Record> rows=new ArrayList<>();for(Record e:service.all("event"))if(!e.get("venue").isBlank())rows.add(e);table(p,rows,"venue","title","start","end","status"); }
    private void utilisation(JPanel p) {for(Record v:service.all("venue")){int count=0,hours=0;for(Record e:service.all("event"))if(e.get("venue").equals(v.id())&&!e.get("status").equals("cancelled")){count++;hours+=(int)java.time.Duration.between(LocalDateTime.parse(e.get("start")),LocalDateTime.parse(e.get("end"))).toHours();}note(p,v.get("name")+"  |  bookings: "+count+"  |  booked hours: "+hours);} }
    private void payments(JPanel p) {table(p,service.all("payment"),"registration","participant","amount","reference","status","reason");action(p,"Verify / reject",()->{Map<String,String> f=form("Payment decision","Payment ID","Decision (approve/reject)","Reason");if(f!=null)service.reviewPayment(f.get("Payment ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));}); }
    private void refunds(JPanel p) {table(p,service.all("refund"),"registration","amount","status","reason");action(p,"Mark paid / reject",()->{Map<String,String> f=form("Refund decision","Refund ID","Decision (approve/reject)","Reason");if(f!=null)service.processRefund(f.get("Refund ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));}); }
    private void balances(JPanel p) {for(Record e:service.all("event")){double paid=0,refund=0,outstanding=0;for(Record r:service.all("registration"))if(r.get("event").equals(e.id())){if(r.get("status").equals("registered")&&List.of("pending","submitted","rejected").contains(r.get("payment")))outstanding+=e.amount("fee");for(Record pay:service.all("payment"))if(pay.get("registration").equals(r.id())&&pay.get("status").equals("verified"))paid+=pay.amount("amount");for(Record f:service.all("refund"))if(f.get("registration").equals(r.id())&&f.get("status").equals("paid"))refund+=f.amount("amount");}note(p,e.get("title")+"  |  payments: RM "+String.format("%.2f",paid)+"  |  refunds: RM "+String.format("%.2f",refund)+"  |  outstanding: RM "+String.format("%.2f",outstanding));} }
    private void fees(JPanel p) {table(p,service.all("event"),"title","status","fee");action(p,"Set event fee",()->{Map<String,String> f=form("Event fee","Event ID","Fee (MYR)");if(f!=null)service.setFee(f.get("Event ID"),f.get("Fee (MYR)"));}); }
    private List<Record> mine(List<Record> rows,String field) {return filter(rows,field,service.current().id());}
    private List<Record> filter(List<Record> rows,String key,String value) {List<Record> out=new ArrayList<>();for(Record r:rows)if(r.get(key).equals(value))out.add(r);return out;}
    private void table(JPanel p,List<Record> rows,String... fields) {String[] headers=new String[fields.length+1];headers[0]="ID";System.arraycopy(fields,0,headers,1,fields.length);DefaultTableModel model=new DefaultTableModel(headers,0){public boolean isCellEditable(int r,int c){return false;}};for(Record r:rows){Object[] cells=new Object[headers.length];cells[0]=r.id();for(int i=0;i<fields.length;i++)cells[i+1]=r.get(fields[i]);model.addRow(cells);}JTable t=new JTable(model);t.setRowHeight(27);t.setAutoCreateRowSorter(true);JScrollPane scroll=new JScrollPane(t);scroll.setAlignmentX(Component.LEFT_ALIGNMENT);scroll.setPreferredSize(new Dimension(900,Math.min(350,Math.max(90,rows.size()*28+35))));scroll.setMaximumSize(new Dimension(Integer.MAX_VALUE,Math.min(350,Math.max(90,rows.size()*28+35))));p.add(scroll);p.add(Box.createVerticalStrut(12));}
    private void note(JPanel p,String s) {JLabel l=new JLabel(s);l.setAlignmentX(Component.LEFT_ALIGNMENT);l.setBorder(BorderFactory.createEmptyBorder(5,0,8,0));p.add(l);}
    private void action(JPanel p,String label,Task task) {JButton b=button(label);b.setAlignmentX(Component.LEFT_ALIGNMENT);p.add(b);p.add(Box.createVerticalStrut(7));b.addActionListener(e->doAction(()->{task.run();showSection();}));}
    private interface Task {void run() throws Exception;}
    private void doAction(Task task) {try{task.run();}catch(Exception e){error(e);}}
    private void error(Exception e) {JOptionPane.showMessageDialog(window,e.getMessage(),"Action could not be completed",JOptionPane.ERROR_MESSAGE);}
    private void message(String s) {JOptionPane.showMessageDialog(window,s);}
    private String ask(String label) {return JOptionPane.showInputDialog(window,label);}
    private boolean decision(String value) {if(value.equalsIgnoreCase("approve"))return true;if(value.equalsIgnoreCase("reject"))return false;throw new IllegalArgumentException("Decision must be approve or reject");}
    private Map<String,String> form(String title,String... labels) {JPanel panel=new JPanel(new GridLayout(0,2,8,8));Map<String,JTextField> fields=new LinkedHashMap<>();for(String label:labels){panel.add(new JLabel(label));JTextField input=new JTextField(28);fields.put(label,input);panel.add(input);}if(JOptionPane.showConfirmDialog(window,panel,title,JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)!=JOptionPane.OK_OPTION)return null;Map<String,String> result=new LinkedHashMap<>();fields.forEach((k,v)->result.put(k,v.getText().trim()));return result;}
}
