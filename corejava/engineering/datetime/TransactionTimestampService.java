
package corejava.engineering.datetime;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionTimestampService {

    public static void main(String[] args) {

        // 1. Record transaction creation time
        Instant createdAt = Instant.now();

        // 2. Payment expires after 30 minutes
        Instant expiresAt = createdAt.plus(Duration.ofMinutes(30));

        // 3. Convert timestamps into Indian timezone
        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");

        ZonedDateTime createdAtIndia = createdAt.atZone(indiaZone);

        ZonedDateTime expiresAtIndia = expiresAt.atZone(indiaZone);

        // 4. Calculate remaining time
        Duration remainingTime = Duration.between(Instant.now(), expiresAt);

        // 5. Format transaction date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss");

        String formattedCreatedAt = createdAtIndia.format(formatter);

        // 6. Parse subscription expiry date
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate subscriptionStart = LocalDate.of(2026, 1, 1);

        LocalDate subscriptionExpiry = LocalDate.parse("31-12-2026", dateFormatter);

        // 7. Calculate subscription period
        Period subscriptionPeriod = Period.between(subscriptionStart, subscriptionExpiry);

        // Output
        System.out.println("Transaction Created: " + formattedCreatedAt);
        System.out.println("Payment Expires: " + expiresAtIndia);
        System.out.println("Remaining Minutes: " + remainingTime.toMinutes());
        System.out.println("Remaining Seconds: " + remainingTime.toSeconds());

        System.out.println("Subscription Start: " + subscriptionStart);
        System.out.println("Subscription Expiry: " + subscriptionExpiry);

        System.out.println(
                "Subscription Duration: "
                        + subscriptionPeriod.getMonths()
                        + " months and "
                        + subscriptionPeriod.getDays()
                        + " days");
    }
}
