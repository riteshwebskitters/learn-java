package corejava.engineering.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionPartitioning {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 1000, 2500, 5000, 7500,
                9000, 12000, 300, 4500);

        Map<Boolean, List<Integer>> partitionedTransactions = transactions.stream()
                .collect(Collectors.partitioningBy(
                        amount -> amount >= 5000));

        System.out.println("High-value transactions: " + partitionedTransactions.get(true));
        System.out.println("Low-value transactions: " + partitionedTransactions.get(false));

        Map<Boolean, Long> transactionCounts = transactions.stream()
                .collect(Collectors.partitioningBy(
                        amount -> amount >= 5000,
                        Collectors.counting()));

        System.out.println(transactionCounts);
    }
}
