package shared;

import java.time.Duration;
import java.time.LocalDateTime;

/** The forms and text file use dates like 2027-01-15T09:00. */
public class EventTime {
    private static LocalDateTime date(String value) {
        try {
            return LocalDateTime.parse(value);
        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Use date and time format YYYY-MM-DDTHH:MM (for example 2027-01-15T09:00)");
        }
    }

    public static String now() {
        return LocalDateTime.now().toString();
    }

    public static String format(String text) {
        return date(text).toString();
    }

    public static boolean isFuture(String text) {
        return date(text).isAfter(LocalDateTime.now());
    }

    public static boolean before(String first, String second) {
        return date(first).isBefore(date(second));
    }

    // A withdrawal exactly at the cutoff is too late.
    public static boolean canRefund(String start, int hours) {
        LocalDateTime cutoff = date(start).minusHours(hours);
        return LocalDateTime.now().isBefore(cutoff);
    }

    // One booking can start at the exact time another ends.
    public static boolean overlaps(String start, String end, String otherStart, String otherEnd) {
        return before(start, otherEnd) && before(otherStart, end);
    }

    public static long wholeHours(String start, String end) {
        Duration length = Duration.between(date(start), date(end));
        return length.toHours();
    }
}
