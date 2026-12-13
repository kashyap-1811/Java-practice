import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class FrontDesk {

    public LocalDate membershipEnd(LocalDate start, int months) {
        return start.plus(Period.ofMonths(months));
    }

    public Period membershipLength(LocalDate start, LocalDate end) {
        return Period.between(start, end);
    }

    public long daysLeft(LocalDate today, LocalDate end) {
        long days = ChronoUnit.DAYS.between(today, end);
        return days > 0 ? days : 0;
    }

    public Duration visitDuration(LocalDateTime checkIn, LocalDateTime checkOut) {
        return Duration.between(checkIn, checkOut);
    }

    public String formatVisit(Duration visit) {
        long hours = visit.toHours();
        long minutes = visit.toMinutes() - hours * 60;

        if (minutes < 10)
            return String.valueOf(hours) + "h 0" +
                   String.valueOf(minutes) + "m";
        return String.valueOf(hours) + "h " +
               String.valueOf(minutes) + "m";
    }
}
