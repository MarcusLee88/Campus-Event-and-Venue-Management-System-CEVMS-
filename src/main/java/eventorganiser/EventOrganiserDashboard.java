package eventorganiser;

import shared.Record;
import shared.SharedDataService;
import ui.RoleDashboard;
import javax.swing.*;
import java.util.*;

/** Organiser pages can be owned by the organiser member of the group. */
public final class EventOrganiserDashboard extends RoleDashboard {
    private final EventOrganiserService actions;

    public EventOrganiserDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        super(service, window, application);
        actions = new EventOrganiserService(service);
    }

    @Override
    public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override
    protected int[] summaryCounts() {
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
    @Override
    protected JPanel render(String section) {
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
        stats(new JLabel[]{page.number0, page.number1, page.number2, page.number3});

        page.note1.setText(page.note1.getText() + service.current().name()+". Your event proposals:");
        table(page.records1, mine(service.all("event"), "organiser"),
                new String[]{"title", "start", "status", "capacity", "venue"});
        return page;
    }

    private EventDetails eventForm() {
        EventForm dialog = new EventForm();
        if (!confirmForm("Event (dates: YYYY-MM-DDTHH:MM)", dialog, 9)) return null;
        EventDetails details = new EventDetails();
        details.title = dialog.title.getText().trim();
        details.description = dialog.description.getText().trim();
        details.category = dialog.categoryId.getText().trim();
        details.policy = dialog.policyId.getText().trim();
        details.start = dialog.start.getText().trim();
        details.end = dialog.end.getText().trim();
        details.deadline = dialog.registrationDeadline.getText().trim();
        details.capacity = dialog.capacity.getText().trim();
        details.fee = dialog.feeMyr.getText().trim();
        return details;
    }

    private JPanel events() {
        MyEventsPage page = new MyEventsPage();
        table(page.records1, mine(service.all("event"), "organiser"),
                new String[]{"title", "start", "end", "deadline", "status", "capacity", "fee", "venue", "remarks"});
        page.dashboard = this;
        table(page.records2, service.all("category"), new String[]{"name"});
        table(page.records3, service.all("policy"), new String[]{"name", "capacity", "refundHours"});
        return page;
    }

    private JPanel requests() {
        VenueRequestsPage page = new VenueRequestsPage();
        table(page.records1, mine(service.all("request"), "organiser"),
                new String[]{"event", "venue", "status", "reason"});
        page.dashboard = this;
        table(page.records2, filter(service.all("venue"), "active", "true"),
                new String[]{"name", "capacity", "location", "facilities"});
        return page;
    }

    private JPanel registrations() {
        RegistrationsPage page = new RegistrationsPage();
        List<Record> own = new ArrayList<>();
        for (Record r:service.all("registration"))
            if (service.get("event", r.get("event")).get("organiser").equals(service.current().id())) own.add(r);
        table(page.records1, own,
                new String[]{"event", "participant", "status", "payment", "confirmation", "attended"});
        page.dashboard = this;
        return page;
    }

    private JPanel updates() {
        UpdatesFeedbackPage page = new UpdatesFeedbackPage();
        List<Record> updates = new ArrayList<>(), feedback = new ArrayList<>();
        for (Record r:service.all("update"))
            if (service.get("event", r.get("event")).get("organiser").equals(service.current().id())) updates.add(r);
        for (Record r:service.all("feedback"))
            if (service.get("event", r.get("event")).get("organiser").equals(service.current().id())) feedback.add(r);
        table(page.records1, updates, new String[]{"event", "message", "date"});
        table(page.records2, feedback, new String[]{"event", "rating", "comment"});
        page.dashboard = this;
        return page;
    }

    void createProposal() throws Exception {
        EventDetails details = eventForm();
        if (details != null) actions.createEvent(details);
    }

    void editDraftRejected() throws Exception {
        String id = ask("Event ID");
        if (id == null) return;
        EventDetails details = eventForm();
        if (details != null) actions.editEvent(id, details);
    }

    void submitProposal() throws Exception {
        String id = ask("Event ID");
        if (id != null) actions.submit(id);
    }

    void openRegistration() throws Exception {
        String id = ask("Event ID");
        if (id != null) actions.registrationSwitch(id, true);
    }

    void closeRegistration() throws Exception {
        String id = ask("Event ID");
        if (id != null) actions.registrationSwitch(id, false);
    }

    void requestVenue() throws Exception {
        RequestVenueForm dialog = new RequestVenueForm();
        if (!confirmForm("Request venue", dialog, 2)) return;
        String eventId = dialog.eventId.getText().trim();
        String venueId = dialog.venueId.getText().trim();
        actions.requestVenue(eventId, venueId);
    }

    void recordAttendance() throws Exception {
        AttendanceForm dialog = new AttendanceForm();
        if (!confirmForm("Attendance", dialog, 2)) return;
        String registrationId = dialog.registrationId.getText().trim();
        String attendedTrueFalse = dialog.attendedTrueFalse.getSelectedItem().toString();
        actions.attendance(registrationId, Boolean.parseBoolean(attendedTrueFalse));
    }

    void publishUpdate() throws Exception {
        EventUpdateForm dialog = new EventUpdateForm();
        if (!confirmForm("Event update", dialog, 2)) return;
        String eventId = dialog.eventId.getText().trim();
        String message = dialog.message.getText().trim();
        actions.update(eventId, message);
    }
}
