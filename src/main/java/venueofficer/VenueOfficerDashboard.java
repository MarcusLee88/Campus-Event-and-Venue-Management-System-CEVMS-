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

    public VenueOfficerDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        super(service, window, application);
        actions = new VenueOfficerService(service);
    }

    @Override
    public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override
    protected int[] summaryCounts() {
        return new int[] {
            service.all("venue").size(),
            count("venue", "active", "true"),
            count("request", "status", "pending"),
            count("request", "status", "approved")
        };
    }
    @Override
    protected JPanel render(String section) {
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
        table(page.records1, service.all("venue"),
                new String[]{"name", "capacity", "location", "facilities", "active"});
        page.dashboard = this;
        return page;
    }

    private void venueForm(String id) throws Exception {
        VenueForm dialog = new VenueForm();
        if (!confirmForm("Venue", dialog, 5)) return;
        String name = dialog.name.getText().trim();
        String capacity = dialog.capacity.getText().trim();
        String location = dialog.location.getText().trim();
        String facilities = dialog.facilities.getText().trim();
        String activeTrueFalse = dialog.activeTrueFalse.getSelectedItem().toString();
        actions.venue(id, name, capacity, location, facilities, Boolean.parseBoolean(activeTrueFalse));
    }
    private JPanel requests() {
        BookingRequestsPage page = new BookingRequestsPage();
        table(page.records1, service.all("request"), new String[]{"event", "venue", "status", "reason"});
        page.dashboard = this;
        return page;
    }

    private JPanel schedule() {
        SchedulePage page = new SchedulePage();
        List<Record> booked = new ArrayList<>();
        for (Record event:service.all("event")) if (!event.get("venue").isBlank()) booked.add(event);
        table(page.records1, booked, new String[]{"venue", "title", "start", "end", "status"});
        return page;
    }

    private JPanel utilisation() {
        UtilisationPage page = new UtilisationPage();
        for (Record venue:service.all("venue")) {
            int bookings = 0; long hours = 0;
            for (Record event:service.all("event")) {
                if (!event.get("venue").equals(venue.id()) || event.get("status").equals("cancelled")) continue;
                bookings++;
                LocalDateTime start = LocalDateTime.parse(event.get("start"));
                LocalDateTime end = LocalDateTime.parse(event.get("end"));
                Duration booking = Duration.between(start, end);
                hours += booking.toHours();
            }
            summary(page.summaries, venue.get("name"), "Bookings: "+bookings+"   •   Booked hours: "+hours);
        }
        return page;
    }

    private JPanel overview() {
        OverviewPage page = new OverviewPage();
        stats(new JLabel[]{page.number0, page.number1, page.number2, page.number3});

        page.note1.setText(page.note1.getText() + service.current().name() + ". Signed in as "
                + service.current().role().label() + ".");
        table(page.records1, service.all("event"),
                new String[]{"title", "start", "status", "capacity", "fee", "venue"});
        return page;
    }

    void addVenue() throws Exception {
        venueForm("");
    }

    void editDeactivateVenue() throws Exception {
        String id = ask("Venue ID"); if (id != null) venueForm(id);
    }

    void approveRejectRequest() throws Exception {
        VenueDecisionForm dialog = new VenueDecisionForm();
        if (!confirmForm("Venue decision", dialog, 3)) return;
        String requestId = dialog.requestId.getText().trim();
        String decisionApproveReject = dialog.decisionApproveReject.getSelectedItem().toString();
        String reason = dialog.reason.getText().trim();
        actions.reviewVenue(requestId, decision(decisionApproveReject), reason);
    }
}
