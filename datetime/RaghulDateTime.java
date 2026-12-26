package datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class RaghulDateTime {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2026, 5, 18), end = LocalDate.of(2026, 7, 17);
        Period gap = Period.between(start, end);
        System.out.println(gap.getMonths() + " months " + gap.getDays() + " days, or " + ChronoUnit.DAYS.between(start, end) + " days");
        System.out.println("next Monday: " + end.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));

        Duration film = Duration.between(LocalTime.of(18, 40), LocalTime.of(21, 5));
        System.out.println("film runs " + film.toHours() + "h " + film.toMinutesPart() + "m");

        DateTimeFormatter style = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a", java.util.Locale.ENGLISH);
        LocalDateTime meeting = LocalDateTime.parse("05 Jan 2027, 09:30 AM", style);
        ZonedDateTime india = meeting.atZone(ZoneId.of("Asia/Kolkata"));
        System.out.println("India " + india.format(style) + " = London " + india.withZoneSameInstant(ZoneId.of("Europe/London")).format(style));
    }
}
