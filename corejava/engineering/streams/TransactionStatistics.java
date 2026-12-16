package corejava.engineering.streams;

import java.util.IntSummaryStatistics;
import java.util.List;

public class TransactionStatistics {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500, 9000);

        int total = transactions.stream()
                .mapToInt(Integer::intValue)
                .sum();

        double average = transactions.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        int minimum = transactions.stream()
                .mapToInt(Integer::intValue)
                .min()
                .orElse(0);

        int maximum = transactions.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);

        IntSummaryStatistics statistics = transactions.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);
        System.out.println("Statistics: " + statistics);
    }
}
