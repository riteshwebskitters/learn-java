package corejava.engineering.streams;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TransactionCollector {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500, 9000,
                2500, 1000, 12000);

        List<String> transactionIds = List.of(
                "TXN1001", "TXN1002", "TXN1003", "TXN1004");

        List<Integer> highValueTransactions = transactions.stream()
                .filter(amount -> amount > 3000)
                .collect(Collectors.toList());

        System.out.println(highValueTransactions);

        Set<Integer> uniqueTransactions = transactions.stream()
                .collect(Collectors.toSet());

        System.out.println(uniqueTransactions);

        String result = transactionIds.stream()
                .collect(Collectors.joining(" | "));

        System.out.println(result);

        long count = transactions.stream()
        .filter(amount -> amount >= 5000).count();

        System.out.println(count);
    }
}
