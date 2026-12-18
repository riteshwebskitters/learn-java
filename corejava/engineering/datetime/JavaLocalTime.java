package corejava.engineering.datetime;

import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class JavaLocalTime {

    public static void localDateTimeCombined() {
        LocalDateTime transactionCreatedAt = LocalDateTime.now();

        LocalDateTime scheduledPayment = LocalDateTime.of(2026, 12, 25, 10, 30);

        LocalDateTime updatedTime = transactionCreatedAt.plusHours(2);

        System.out.println("Created At: " + transactionCreatedAt);
        System.out.println("Scheduled Payment: " + scheduledPayment);
        System.out.println("Updated Time: " + updatedTime);
    }

    public static void localtime() {
        LocalTime currentTime = LocalTime.now();

        LocalTime openingTime = LocalTime.of(9, 30);
        LocalTime closingTime = LocalTime.of(18, 30);

        LocalTime processingTime = LocalTime.of(14, 45, 30);

        System.out.println("Current Time: " + currentTime);
        System.out.println("Opening Time: " + openingTime);
        System.out.println("Closing Time: " + closingTime);
        System.out.println("Processing Time: " + processingTime);

        System.out.println("After opening: " + currentTime.isAfter(openingTime));
    }

    public static void zonedTimeDate() {
        ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime newYorkTime = indiaTime.withZoneSameInstant(
                ZoneId.of("America/New_York"));

        System.out.println("India: " + indiaTime);
        System.out.println("New York: " + newYorkTime);
    }

    public static void instantDemo() {
        Instant transactionTimestamp = Instant.now();

        System.out.println("Transaction Timestamp: " + transactionTimestamp);

        Instant paymentExpiry = transactionTimestamp.plusSeconds(3600);

        System.out.println("Payment Expiry: " + paymentExpiry);
    }

    public static void durationDemo() {
        LocalTime paymentStarted = LocalTime.of(10, 30);

        LocalTime paymentCompleted = LocalTime.of(10, 32, 45);

        Duration processingDuration = Duration.between(paymentStarted, paymentCompleted);

        System.out.println("Seconds: " + processingDuration.getSeconds());
        System.out.println("Minutes: " + processingDuration.toMinutes());
        System.out.println("Milliseconds: " + processingDuration.toMillis());
    }

    public static void periodDemo() {
        LocalDate subscriptionStarted = LocalDate.of(2026, 1, 1);

        LocalDate subscriptionExpires = LocalDate.of(2026, 12, 18);

        Period subscriptionPeriod = Period.between(subscriptionStarted, subscriptionExpires);

        System.out.println("Years: " + subscriptionPeriod.getYears());
        System.out.println("Months: " + subscriptionPeriod.getMonths());
        System.out.println("Days: " + subscriptionPeriod.getDays());
    }

    public static void formattingDate() {
        LocalDate paymentDate = LocalDate.of(2026, 12, 18);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedDate = paymentDate.format(formatter);

        System.out.println(formattedDate);
    }

    public static void main(String[] args) {
        // localDateTimeCombined();
        // zonedTimeDate();
        // instantDemo();
        // durationDemo();

        // periodDemo();
        formattingDate();
    }
}
