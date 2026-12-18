package corejava.engineering.datetime;

import java.time.LocalDate;

public class LocalDateTime {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        LocalDate paymentDate = LocalDate.of(2026, 12, 25);

        LocalDate nextPaymentDate = paymentDate.plusMonths(1);

        LocalDate previousPaymentDate = paymentDate.minusDays(5);

        System.out.println("Today: " + today);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Next Payment: " + nextPaymentDate);
        System.out.println("Previous Payment: " + previousPaymentDate);

        System.out.println("Year: " + paymentDate.getYear());
        System.out.println("Month: " + paymentDate.getMonth());
        System.out.println("Day: " + paymentDate.getDayOfMonth());
    }
}
