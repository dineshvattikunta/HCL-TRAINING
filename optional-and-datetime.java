import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

// Optional & Date/Time API: avoiding null checks with Optional, LocalDate, LocalTime, Period, Duration

class OptionalAndDateTime {

    static Optional<String> findEmail(String user) {
        if ("admin".equals(user)) {
            return Optional.of("admin@site.com");
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        // Optional avoids NullPointerException without manual if(x != null) checks
        String email1 = findEmail("admin").map(String::toUpperCase).orElse("Not Found");
        String email2 = findEmail("guest").orElse("default@site.com");
        System.out.println("Admin email: " + email1);
        System.out.println("Guest email: " + email2);

        findEmail("admin").ifPresent(e -> System.out.println("Sending mail to: " + e));

        // java.time classes (thread-safe and immutable)
        LocalDate today = LocalDate.now();
        LocalDate startDate = LocalDate.of(2026, Month.JANUARY, 15);
        LocalTime nowTime = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.of(today, nowTime);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("Current date & time: " + dateTime.format(fmt));
        System.out.println("Next week date: " + today.plusDays(7));

        // Period for date difference, Duration for time difference
        Period p = Period.between(startDate, today);
        System.out.println("Time since start: " + p.getMonths() + " months, " + p.getDays() + " days");

        Duration shift = Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30));
        System.out.println("Work shift hours: " + shift.toHours());

        // Timezone conversion
        ZonedDateTime ist = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utc = ist.withZoneSameInstant(ZoneOffset.UTC);
        System.out.println("IST time: " + ist.toLocalTime());
        System.out.println("UTC time: " + utc.toLocalTime());
    }
}
