package edu.apu.cevms.roles.participant;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import edu.apu.cevms.ui.RoleDashboard;
import edu.apu.cevms.auth.AuthenticationService;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/** Participant pages and event search. */
public final class ParticipantDashboard extends RoleDashboard {
    private final ParticipantService actions;
    public ParticipantDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new ParticipantService(service); }
    @Override protected void render(String section,JPanel page) {
        switch(section) {
            case "Find Events" -> findEvents(page);
            case "My Registrations" -> registrations(page);
            case "History & Feedback" -> history(page);
            case "Profile" -> profile(page);
        }
    }
    @Override protected void overview(JPanel page) {
        note(page,"Welcome, "+service.current().name()+". Events open for registration:");
        table(page,filter(service.all("event"),"status","open"),"title","start","capacity","fee","venue");
    }
    private void findEvents(JPanel page) {
        JTextField date=new JTextField(10), category=new JTextField(25);
        JCheckBox available=new JCheckBox("Available places only");
        JPanel filters=new JPanel(new FlowLayout(FlowLayout.LEFT));
        filters.add(new JLabel("Date (YYYY-MM-DD)")); filters.add(date);
        filters.add(new JLabel("Category ID")); filters.add(category); filters.add(available);
        JButton search=button("Search"); filters.add(search); page.add(filters);
        JPanel results=new JPanel(); results.setLayout(new BoxLayout(results,BoxLayout.Y_AXIS)); page.add(results);
        search.addActionListener(e->{
            results.removeAll(); List<Record> matches=new ArrayList<>();
            for(Record event:service.all("event")) {
                if(!event.get("status").equals("open")) continue;
                if(!date.getText().isBlank() && !event.get("start").startsWith(date.getText().trim())) continue;
                if(!category.getText().isBlank() && !event.get("category").equals(category.getText().trim())) continue;
                if(available.isSelected() && service.activeRegistrations(event.id())>=event.number("capacity")) continue;
                matches.add(event);
            }
            table(results,matches,"title","category","start","deadline","capacity","fee","venue");
            results.revalidate(); results.repaint();
        });
        search.doClick();
        action(page,"Register",()->{
            String id=ask("Event ID");
            if(id!=null) { Record registration=actions.register(id); message("Registration confirmed. Code: "+registration.get("confirmation")); }
        });
        note(page,"Categories"); table(page,service.all("category"),"name");
    }
    private void registrations(JPanel page) {
        table(page,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");
        action(page,"Withdraw",()->{ String id=ask("Registration ID"); if(id!=null) actions.withdraw(id); });
        action(page,"Submit payment reference",()->{
            Map<String,String> f=form("Payment","Registration ID","Amount","Reference");
            if(f!=null) actions.submitPayment(f.get("Registration ID"),f.get("Amount"),f.get("Reference"));
        });
    }
    private void history(JPanel page) {
        table(page,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");
        action(page,"Rate attended event",()->{
            Map<String,String> f=form("Feedback","Event ID","Rating (1-5)","Comment");
            if(f!=null) actions.feedback(f.get("Event ID"),f.get("Rating (1-5)"),f.get("Comment"));
        });
    }
    private void profile(JPanel page) {
        table(page,List.of(service.current().data()),"name","email","phone","role");
        action(page,"Edit profile",()->{
            Map<String,String> f=form("My profile","Name","Phone");
            if(f!=null) new AuthenticationService(service).profile(f.get("Name"),f.get("Phone"));
        });
    }
}
