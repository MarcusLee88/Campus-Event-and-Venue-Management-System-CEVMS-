package eventorganiser;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import javax.swing.*;
import java.util.*;

/** Organiser pages can be owned by the organiser member of the group. */
public final class EventOrganiserDashboard extends RoleDashboard {
    private final EventOrganiserService actions;
    public EventOrganiserDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new EventOrganiserService(service); }
    @Override public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override protected int[] summaryCounts() {
        int openEvents = 0;
        int registrations = 0;
        for (Record event : service.all("event")) {
            if (event.get("organiser").equals(service.current().id())
                    && event.get("status").equals("open")) openEvents++;
        }
        for (Record registration : service.all("registration")) {
            Record event = service.get("event", registration.get("event"));
            if (event.get("organiser").equals(service.current().id())) registrations++;
        }
        return new int[] {
            count("event", "organiser", service.current().id()),
            openEvents,
            count("request", "organiser", service.current().id()),
            registrations
        };
    }
    @Override protected JPanel render(String section) {
        switch (section) {
            case "Overview": return overview();
            case "My Events": return events();
            case "Venue Requests": return requests();
            case "Registrations": return registrations();
            case "Updates & Feedback": return updates();
            default: throw new IllegalArgumentException("Unknown page " + section);
        }
    }
    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(page.number0, page.number1, page.number2, page.number3);


        page.note1.setText(page.note1.getText() + service.current().name()+". Your event proposals:");
        table(page.records1,mine(service.all("event"),"organiser"),"title","start","status","capacity","venue");
        return page;
    }

    private Map<String,String> eventForm() {
        EventForm dialog = new EventForm();
        Map<String,String> f = form("Event (dates: YYYY-MM-DDTHH:MM)", dialog,
                new String[]{"Title", "Description", "Category ID", "Policy ID", "Start", "End", "Registration deadline", "Capacity", "Fee (MYR)"},
                dialog.title, dialog.description, dialog.categoryId, dialog.policyId, dialog.start, dialog.end, dialog.registrationDeadline, dialog.capacity, dialog.feeMyr);
        if(f==null) return null;
        String[] fields={"title","description","category","policy","start","end","deadline","capacity","fee"};
        String[] labels={"Title","Description","Category ID","Policy ID","Start","End","Registration deadline","Capacity","Fee (MYR)"};
        Map<String,String> values=new HashMap<>();
        for(int i=0;i<fields.length;i++) values.put(fields[i],f.get(labels[i]));
        return values;
    }
    private JPanel events() {
        MyEventsPage page = new MyEventsPage();
        table(page.records1,mine(service.all("event"),"organiser"),"title","start","end","deadline","status","capacity","fee","venue","remarks");
        action(page.createProposalButton, ()->{ Map<String,String> f=eventForm(); if(f!=null) actions.createEvent(f); });
        action(page.editDraftRejectedButton, ()->{
            String id=ask("Event ID");
            if(id!=null) { Map<String,String> f=eventForm(); if(f!=null) actions.editEvent(id,f); }
        });
        action(page.submitProposalButton, ()->{ String id=ask("Event ID"); if(id!=null) actions.submit(id); });
        action(page.openRegistrationButton, ()->{ String id=ask("Event ID"); if(id!=null) actions.registrationSwitch(id,true); });
        action(page.closeRegistrationButton, ()->{ String id=ask("Event ID"); if(id!=null) actions.registrationSwitch(id,false); });
        table(page.records2,service.all("category"),"name");
        table(page.records3,service.all("policy"),"name","capacity","refundHours");
        return page;
    }

    private JPanel requests() {
        VenueRequestsPage page = new VenueRequestsPage();
        table(page.records1,mine(service.all("request"),"organiser"),"event","venue","status","reason");
        action(page.requestVenueButton, ()->{
            RequestVenueForm dialog = new RequestVenueForm();
            Map<String,String> f = form("Request venue", dialog,
                    new String[]{"Event ID", "Venue ID"},
                    dialog.eventId, dialog.venueId);
            if(f!=null) actions.requestVenue(f.get("Event ID"),f.get("Venue ID"));
        });
        table(page.records2,filter(service.all("venue"),"active","true"),"name","capacity","location","facilities");
        return page;
    }

    private JPanel registrations() {
        RegistrationsPage page = new RegistrationsPage();
        List<Record> own=new ArrayList<>();
        for(Record r:service.all("registration"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) own.add(r);
        table(page.records1,own,"event","participant","status","payment","confirmation","attended");
        action(page.recordAttendanceButton, ()->{
            AttendanceForm dialog = new AttendanceForm();
            Map<String,String> f = form("Attendance", dialog,
                    new String[]{"Registration ID", "Attended (true/false)"},
                    dialog.registrationId, dialog.attendedTrueFalse);
            if(f!=null) actions.attendance(f.get("Registration ID"),Boolean.parseBoolean(f.get("Attended (true/false)")));
        });
        return page;
    }

    private JPanel updates() {
        UpdatesFeedbackPage page = new UpdatesFeedbackPage();
        List<Record> updates=new ArrayList<>(), feedback=new ArrayList<>();
        for(Record r:service.all("update"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) updates.add(r);
        for(Record r:service.all("feedback"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) feedback.add(r);
        table(page.records1,updates,"event","message","date");
        table(page.records2,feedback,"event","rating","comment");
        action(page.publishUpdateButton, ()->{
            EventUpdateForm dialog = new EventUpdateForm();
            Map<String,String> f = form("Event update", dialog,
                    new String[]{"Event ID", "Message"},
                    dialog.eventId, dialog.message);
            if(f!=null) actions.update(f.get("Event ID"),f.get("Message"));
        });
        return page;
    }

}
