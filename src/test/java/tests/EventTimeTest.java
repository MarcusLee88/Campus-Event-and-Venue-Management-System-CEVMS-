package tests;

import shared.EventTime;

public class EventTimeTest {
    public static void main(String[] args) {
        String start = "2028-02-29T23:00";
        String end = "2028-03-01T01:30";
        String later = "2028-03-01T02:00";
        if (EventTime.wholeHours(start, end) != 2) throw new AssertionError("Overnight hours");
        if (EventTime.overlaps(start, end, end, later)) throw new AssertionError("Adjacent bookings");
        if (!EventTime.overlaps(start, end, start, later)) throw new AssertionError("Overlapping bookings");
        if (EventTime.before(start, start)) throw new AssertionError("Equal times");
        if (EventTime.canRefund(EventTime.now(), 0)) throw new AssertionError("Refund cutoff");
        try {
            EventTime.format("2027-02-29T09:00");
            throw new AssertionError("Invalid date accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println("Date checks passed");
        }
    }
}
