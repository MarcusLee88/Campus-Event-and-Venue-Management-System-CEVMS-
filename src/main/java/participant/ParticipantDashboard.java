package participant;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import ui.Dialogs;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/** Participant pages and event search. */
public final class ParticipantDashboard extends RoleDashboard {
    private final ParticipantService actions;
    public ParticipantDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new ParticipantService(service); }
    @Override public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override protected int[] summaryCounts() {
        int attended = 0;
        for (Record registration : service.all("registration")) {
            if (registration.get("participant").equals(service.current().id())
                    && registration.get("attended").equals("true")) attended++;
        }
        return new int[] {
            count("event", "status", "open"),
            count("registration", "participant", service.current().id()),
            attended,
            count("feedback", "participant", service.current().id())
        };
    }
    @Override protected JPanel render(String section) {
        switch (section) {
            case "Overview": return overview();
            case "Find Events": return findEvents();
            case "My Registrations": return registrations();
            case "History & Feedback": return history();
            default: throw new IllegalArgumentException("Unknown page " + section);
        }
    }
    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(page.number0, page.number1, page.number2, page.number3);


        page.note1.setText(page.note1.getText() + service.current().name()+". Events open for registration:");
        table(page.records1,filter(service.all("event"),"status","open"),"title","start","capacity","fee","venue");
        return page;
    }

    private JPanel findEvents() {
        FindEventsPage page = new FindEventsPage();
        JTextField date = page.date, category = page.category;
        JCheckBox available = page.available;
        JButton search = page.search;
        search.addActionListener(e->{
            List<Record> matches=new ArrayList<>();
            for(Record event:service.all("event")) {
                if(!event.get("status").equals("open")) continue;
                if(!date.getText().isBlank() && !event.get("start").startsWith(date.getText().trim())) continue;
                if(!category.getText().isBlank() && !event.get("category").equals(category.getText().trim())) continue;
                if(available.isSelected() && service.activeRegistrations(event.id())>=event.number("capacity")) continue;
                matches.add(event);
            }
            table(page.records1,matches,"title","category","start","deadline","capacity","fee","venue");
            page.revalidate(); page.repaint();
        });
        search.doClick();
        action(page.registerButton, ()->{
            String id=ask("Event ID");
            if(id!=null) { Record registration=actions.register(id); message("Registration confirmed. Code: "+registration.get("confirmation")); }
        });
        table(page.records2,service.all("category"),"name");
        return page;
    }

    private JPanel registrations() {
        MyRegistrationsPage page = new MyRegistrationsPage();
        table(page.records1,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");
        action(page.withdrawButton, ()->{ String id=ask("Registration ID"); if(id!=null) actions.withdraw(id); });
        action(page.submitPaymentReferenceButton, ()->{
            PaymentForm dialog = new PaymentForm();
            Map<String,String> f = form("Payment", dialog,
                    new String[]{"Registration ID", "Amount", "Reference"},
                    dialog.registrationId, dialog.amount, dialog.reference);
            if(f!=null) actions.submitPayment(f.get("Registration ID"),f.get("Amount"),f.get("Reference"));
        });
        return page;
    }

    private JPanel history() {
        HistoryFeedbackPage page = new HistoryFeedbackPage();
        table(page.records1,mine(service.all("registration"),"participant"),"event","status","payment","confirmation","attended");
        action(page.rateAttendedEventButton, ()->{
            FeedbackForm dialog = new FeedbackForm();
            Map<String,String> f = form("Feedback", dialog,
                    new String[]{"Event ID", "Rating (1-5)", "Comment"},
                    dialog.eventId, dialog.rating15, dialog.comment);
            if(f!=null) actions.feedback(f.get("Event ID"),f.get("Rating (1-5)"),f.get("Comment"));
        });
        return page;
    }

}
