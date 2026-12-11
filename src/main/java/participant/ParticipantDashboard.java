package participant;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Theme;
import login.AuthenticationService;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/** Participant pages and event search. */
public final class ParticipantDashboard extends RoleDashboard {
    private final ParticipantService actions;
    public ParticipantDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new ParticipantService(service); }
    @Override protected String[][] summaryCards() {
        int attended = 0;
        for (Record registration : service.all("registration")) {
            if (registration.get("participant").equals(service.current().id())
                    && registration.get("attended").equals("true")) attended++;
        }
        return new String[][] {
            {"AVAILABLE EVENTS", String.valueOf(count("event", "status", "open")), "Open now"},
            {"MY REGISTRATIONS", String.valueOf(count("registration", "participant", service.current().id())), "Event sign-ups"},
            {"ATTENDED", String.valueOf(attended), "Events attended"},
            {"MY FEEDBACK", String.valueOf(count("feedback", "participant", service.current().id())), "Reviews shared"}
        };
    }
    @Override protected void render(String section,JPanel page) {
        switch (section) {
            case "Find Events": findEvents(page); break;
            case "My Registrations": registrations(page); break;
            case "History & Feedback": history(page); break;
            case "Profile": profile(page); break;
            default: break;
        }
    }
    @Override protected void overview(JPanel page) {
        stats(page);
        note(page,"Welcome, "+service.current().name()+". Events open for registration:");
        table(page,filter(service.all("event"),"status","open"),"title","start","capacity","fee","venue");
    }
    private void findEvents(JPanel page) {
        JTextField date=Theme.field(), category=Theme.field();
        date.setPreferredSize(new Dimension(170,42));
        category.setPreferredSize(new Dimension(270,42));
        JCheckBox available=new JCheckBox("Available places only");
        available.setOpaque(false);
        available.setFont(Theme.font(14,false));
        JPanel filters=new JPanel(new FlowLayout(FlowLayout.LEFT));
        filters.setOpaque(false);
        filters.setAlignmentX(Component.LEFT_ALIGNMENT);
        filters.setMaximumSize(new Dimension(Integer.MAX_VALUE,100));
        filters.add(Theme.label("Date (YYYY-MM-DD)")); filters.add(date);
        filters.add(Theme.label("Category ID")); filters.add(category); filters.add(available);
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
        table(page,List.of(service.current().data()),"name","email","phone","role","roleId");
        action(page,"Edit profile",()->{
            Map<String,String> f=form("My profile","Name","Phone");
            if(f!=null) new AuthenticationService(service).profile(f.get("Name"),f.get("Phone"));
        });
    }
}
