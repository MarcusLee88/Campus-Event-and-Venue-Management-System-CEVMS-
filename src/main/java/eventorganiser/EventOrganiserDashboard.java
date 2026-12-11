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
    @Override protected String[][] summaryCards() {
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
        return new String[][] {
            {"MY EVENTS", String.valueOf(count("event", "organiser", service.current().id())), "Proposals created"},
            {"OPEN EVENTS", String.valueOf(openEvents), "Taking registrations"},
            {"VENUE REQUESTS", String.valueOf(count("request", "organiser", service.current().id())), "Requests made"},
            {"REGISTRATIONS", String.valueOf(registrations), "For my events"}
        };
    }
    @Override protected void render(String section,JPanel page) {
        switch (section) {
            case "My Events": events(page); break;
            case "Venue Requests": requests(page); break;
            case "Registrations": registrations(page); break;
            case "Updates & Feedback": updates(page); break;
            default: break;
        }
    }
    @Override protected void overview(JPanel page) {
        stats(page);
        note(page,"Welcome, "+service.current().name()+". Your event proposals:");
        table(page,mine(service.all("event"),"organiser"),"title","start","status","capacity","venue");
    }
    private Map<String,String> eventForm() {
        Map<String,String> f=form("Event (dates: YYYY-MM-DDTHH:MM)","Title","Description","Category ID","Policy ID","Start","End","Registration deadline","Capacity","Fee (MYR)");
        if(f==null) return null;
        String[] fields={"title","description","category","policy","start","end","deadline","capacity","fee"};
        String[] labels={"Title","Description","Category ID","Policy ID","Start","End","Registration deadline","Capacity","Fee (MYR)"};
        Map<String,String> values=new HashMap<>();
        for(int i=0;i<fields.length;i++) values.put(fields[i],f.get(labels[i]));
        return values;
    }
    private void events(JPanel page) {
        note(page,"Use the Categories and Policies IDs below. Times use local Malaysia time.");
        table(page,mine(service.all("event"),"organiser"),"title","start","end","deadline","status","capacity","fee","venue","remarks");
        action(page,"Create proposal",()->{ Map<String,String> f=eventForm(); if(f!=null) actions.createEvent(f); });
        action(page,"Edit draft / rejected",()->{
            String id=ask("Event ID");
            if(id!=null) { Map<String,String> f=eventForm(); if(f!=null) actions.editEvent(id,f); }
        });
        action(page,"Submit proposal",()->{ String id=ask("Event ID"); if(id!=null) actions.submit(id); });
        action(page,"Open registration",()->{ String id=ask("Event ID"); if(id!=null) actions.registrationSwitch(id,true); });
        action(page,"Close registration",()->{ String id=ask("Event ID"); if(id!=null) actions.registrationSwitch(id,false); });
        note(page,"Categories"); table(page,service.all("category"),"name");
        note(page,"Policies"); table(page,service.all("policy"),"name","capacity","refundHours");
    }
    private void requests(JPanel page) {
        table(page,mine(service.all("request"),"organiser"),"event","venue","status","reason");
        action(page,"Request venue",()->{
            Map<String,String> f=form("Request venue","Event ID","Venue ID");
            if(f!=null) actions.requestVenue(f.get("Event ID"),f.get("Venue ID"));
        });
        note(page,"Available venues");
        table(page,filter(service.all("venue"),"active","true"),"name","capacity","location","facilities");
    }
    private void registrations(JPanel page) {
        List<Record> own=new ArrayList<>();
        for(Record r:service.all("registration"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) own.add(r);
        table(page,own,"event","participant","status","payment","confirmation","attended");
        action(page,"Record attendance",()->{
            Map<String,String> f=form("Attendance","Registration ID","Attended (true/false)");
            if(f!=null) actions.attendance(f.get("Registration ID"),Boolean.parseBoolean(f.get("Attended (true/false)")));
        });
    }
    private void updates(JPanel page) {
        List<Record> updates=new ArrayList<>(), feedback=new ArrayList<>();
        for(Record r:service.all("update"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) updates.add(r);
        for(Record r:service.all("feedback"))
            if(service.get("event",r.get("event")).get("organiser").equals(service.current().id())) feedback.add(r);
        note(page,"Updates"); table(page,updates,"event","message","date");
        note(page,"Feedback"); table(page,feedback,"event","rating","comment");
        action(page,"Publish update",()->{
            Map<String,String> f=form("Event update","Event ID","Message");
            if(f!=null) actions.update(f.get("Event ID"),f.get("Message"));
        });
    }
}
