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

    public ParticipantDashboard(SharedDataService service, JFrame window, ui.Navigation application) {
        super(service, window, application);
        actions = new ParticipantService(service);
    }

    @Override
    public JPanel sidebar() {
        Sidebar menu = new Sidebar();
        connectMenu(menu.buttons());
        return menu;
    }

    @Override
    protected int[] summaryCounts() {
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
    @Override
    protected JPanel render(String section) {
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
        stats(new JLabel[]{page.number0, page.number1, page.number2, page.number3});

        page.note1.setText(page.note1.getText() + service.current().name()+". Events open for registration:");
        table(page.records1, filter(service.all("event"), "status", "open"),
                new String[]{"title", "start", "capacity", "fee", "venue"});
        return page;
    }

    private JPanel findEvents() {
        FindEventsPage page = new FindEventsPage();
        page.dashboard = this;
        search(page);
        table(page.records2, service.all("category"), new String[]{"name"});
        return page;
    }

    void search(FindEventsPage page) {
        String date = page.date.getText().trim();
        String category = page.category.getText().trim();
        List<Record> matches = new ArrayList<>();
        for (Record event : service.all("event")) {
            if (!event.get("status").equals("open")) continue;
            if (!date.isEmpty() && !event.get("start").startsWith(date)) continue;
            if (!category.isEmpty() && !event.get("category").equals(category)) continue;
            if (page.available.isSelected() && service.activeRegistrations(event.id()) >= event.number("capacity")) continue;
            matches.add(event);
        }
        table(page.records1, matches,
                new String[]{"title", "category", "start", "deadline", "capacity", "fee", "venue"});
        page.revalidate();
        page.repaint();
    }

    private JPanel registrations() {
        MyRegistrationsPage page = new MyRegistrationsPage();
        table(page.records1, mine(service.all("registration"), "participant"),
                new String[]{"event", "status", "payment", "confirmation", "attended"});
        page.dashboard = this;
        return page;
    }

    private JPanel history() {
        HistoryFeedbackPage page = new HistoryFeedbackPage();
        table(page.records1, mine(service.all("registration"), "participant"),
                new String[]{"event", "status", "payment", "confirmation", "attended"});
        page.dashboard = this;
        return page;
    }

    void register() throws Exception {
        String id = ask("Event ID");
        if (id == null) return;
        Record registration = actions.register(id);
        message("Registration confirmed. Code: " + registration.get("confirmation"));
    }

    void withdraw() throws Exception {
        String id = ask("Registration ID");
        if (id != null) actions.withdraw(id);
    }

    void submitPaymentReference() throws Exception {
        PaymentForm dialog = new PaymentForm();
        if (!confirmForm("Payment", dialog, 3)) return;
        String registrationId = dialog.registrationId.getText().trim();
        String amount = dialog.amount.getText().trim();
        String reference = dialog.reference.getText().trim();
        actions.submitPayment(registrationId, amount, reference);
    }

    void rateAttendedEvent() throws Exception {
        FeedbackForm dialog = new FeedbackForm();
        if (!confirmForm("Feedback", dialog, 3)) return;
        String eventId = dialog.eventId.getText().trim();
        String rating15 = dialog.rating15.getSelectedItem().toString();
        String comment = dialog.comment.getText().trim();
        actions.feedback(eventId, rating15, comment);
    }
}
