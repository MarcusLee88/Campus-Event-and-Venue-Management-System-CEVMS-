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
    @Override public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override protected int[] summaryCounts() {
        return new int[] {
            service.all("venue").size(),
            count("venue", "active", "true"),
            count("request", "status", "pending"),
            count("request", "status", "approved")
        };
    }
    @Override protected JPanel render(String section) {
        switch (section) {
            case "Overview": return overview();
            case "Venues": return venues();
            case "Booking Requests": return requests();
            case "Schedule": return schedule();
            case "Utilisation": return utilisation();
            default: throw new IllegalArgumentException("Unknown page " + section);
        }
    }
    private JPanel venues() {
        VenuesPage page = new VenuesPage();
        table(page.records1,service.all("venue"),"name","capacity","location","facilities","active");
        action(page.addVenueButton, ()->venueForm(""));
        action(page.editDeactivateVenueButton, ()->{
            String id=ask("Venue ID"); if(id!=null) venueForm(id);
        });
        return page;
    }

    private void venueForm(String id) throws Exception {
        VenueForm dialog = new VenueForm();
        Map<String,String> f = form("Venue", dialog,
                new String[]{"Name", "Capacity", "Location", "Facilities", "Active (true/false)"},
                dialog.name, dialog.capacity, dialog.location, dialog.facilities, dialog.activeTrueFalse);
        if(f!=null) actions.venue(id,f.get("Name"),f.get("Capacity"),f.get("Location"),f.get("Facilities"),Boolean.parseBoolean(f.get("Active (true/false)")));
    }
    private JPanel requests() {
        BookingRequestsPage page = new BookingRequestsPage();
        table(page.records1,service.all("request"),"event","venue","status","reason");
        action(page.approveRejectRequestButton, ()->{
            VenueDecisionForm dialog = new VenueDecisionForm();
            Map<String,String> f = form("Venue decision", dialog,
                    new String[]{"Request ID", "Decision (approve/reject)", "Reason"},
                    dialog.requestId, dialog.decisionApproveReject, dialog.reason);
            if(f!=null) actions.reviewVenue(f.get("Request ID"),decision(f.get("Decision (approve/reject)")),f.get("Reason"));
        });
        return page;
    }

    private JPanel schedule() {
        SchedulePage page = new SchedulePage();
        List<Record> booked=new ArrayList<>();
        for(Record event:service.all("event")) if(!event.get("venue").isBlank()) booked.add(event);
        table(page.records1,booked,"venue","title","start","end","status");
        return page;
    }

    private JPanel utilisation() {
        UtilisationPage page = new UtilisationPage();
        for(Record venue:service.all("venue")) {
            int bookings=0; long hours=0;
            for(Record event:service.all("event")) {
                if(!event.get("venue").equals(venue.id()) || event.get("status").equals("cancelled")) continue;
                bookings++;
                hours+=Duration.between(LocalDateTime.parse(event.get("start")),LocalDateTime.parse(event.get("end"))).toHours();
            }
            summary(page.summaries,venue.get("name"),"Bookings: "+bookings+"   •   Booked hours: "+hours);
        }
        return page;
    }

    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(page.number0, page.number1, page.number2, page.number3);


        page.note1.setText(page.note1.getText() + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page.records1, service.all("event"), "title", "start", "status", "capacity", "fee", "venue");
        return page;
    }


}
