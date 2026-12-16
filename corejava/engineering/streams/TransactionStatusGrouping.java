package corejava.engineering.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionStatusGrouping {
    public static void main(String[] args) {
        List<String> statuses = List.of(
                "SUCCESS", "FAILED", "SUCCESS",
                "PENDING", "FAILED", "SUCCESS",
                "REFUNDED", "PENDING");

        Map<String, List<String>> groupedStatuses = statuses.stream().collect(Collectors.groupingBy(status -> status));

        System.out.println(groupedStatuses);

        Map<String, Long> statusCounts = statuses.stream()
                .collect(Collectors.groupingBy(
                        status -> status,
                        Collectors.counting()));

        System.out.println(statusCounts);
    }
}
