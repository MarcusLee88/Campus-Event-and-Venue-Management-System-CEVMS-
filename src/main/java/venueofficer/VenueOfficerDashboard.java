package venueofficer;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import javax.swing.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

/** Venue inventory, approvals, schedule, and utilisation. */
public final class VenueOfficerDashboard extends RoleDashboard {
    private final VenueOfficerService actions;
    public VenueOfficerDashboard(SharedDataService service,JFrame window,Runnable refresh) { super(service,window,refresh); actions=new VenueOfficerService(service); }
    @Override protected String[][] summaryCards() {
        return new String[][] {
            {"VENUES", String.valueOf(service.all("venue").size()), "In inventory"},
            {"ACTIVE VENUES", String.valueOf(count("venue", "active", "true")), "Available to book"},
            {"PENDING", String.valueOf(count("request", "status", "pending")), "Requests to review"},
            {"CONFIRMED", String.valueOf(count("request", "status", "approved")), "Approved bookings"}
        };
    }
    @Override protected void render(String section,JPanel page) {
        switch (section) {
            case "Venues": venues(page); break;
            case "Booking Requests": requests(page); break;
            case "Schedule": schedule(page); break;
            case "Utilisation": utilisation(page); break;
            default: break;
        }
    }
    private void venues(JPanel page) {
        table(page,service.all("venue"),"name","capacity","location","facilities","active");
        action(page,"Add venue",()->venueForm(""));
        action(page,"Edit / deactivate venue",()->{
            String id=ask("Venue ID"); if(id!=null) venueForm(id);
        });
    }
    private void venueForm(String id) throws Exception {
        Map<String,String> f=form("Venue","Name","Capacity","Location","Facilities","Active (true/false)");
        if(f!=null) actions.venue(id,f.get("Name"),f.get("Capacity"),f.get("Location"),f.get("Facilities"),Boolean.parseBoolean(f.get("Active (true/false)")));
    }
    private void requests(JPanel page) {
        table(page,service.all("request"),"event","venue","status","reason");
        action(page,"Approve / reject request",()->{
            Map<String,String> f=form("Venue decision","Request ID","Decision (approve/reject)","Reason");
            if(f!=null) actions.reviewVenue(f.get("Request ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
    }
    private void schedule(JPanel page) {
        List<Record> booked=new ArrayList<>();
        for(Record event:service.all("event")) if(!event.get("venue").isBlank()) booked.add(event);
        table(page,booked,"venue","title","start","end","status");
    }
    private void utilisation(JPanel page) {
        for(Record venue:service.all("venue")) {
            int bookings=0; long hours=0;
            for(Record event:service.all("event")) {
                if(!event.get("venue").equals(venue.id()) || event.get("status").equals("cancelled")) continue;
                bookings++;
                hours+=Duration.between(LocalDateTime.parse(event.get("start")),LocalDateTime.parse(event.get("end"))).toHours();
            }
            summary(page,venue.get("name"),"Bookings: "+bookings+"   •   Booked hours: "+hours);
        }
    }
}
