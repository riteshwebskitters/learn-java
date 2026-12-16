
package corejava.engineering.streams;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionReport {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 1000, 2500, 5000, 7500,
                9000, 12000, 300, 4500);

        int total = transactions.stream()
                .mapToInt(Integer::intValue)
                .sum();

        double average = transactions.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        List<Integer> aboveThreshold = transactions.stream()
                .filter(amount -> amount > 5000)
                .collect(Collectors.toList());

        long totalCount = transactions.stream()
                .filter(amount -> amount > 5000)
                .count();

        IntSummaryStatistics statistics = transactions.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        System.out.println("Total sum: " + total);
        System.out.println("Average: " + average);
        System.out.println("Transactions above 5,000: " + aboveThreshold);
        System.out.println("Total Count: " + totalCount);
        System.out.println("Highest transaction: " + statistics.getMax());
        System.out.println("Lowest transaction: " + statistics.getMin());
    }
}
