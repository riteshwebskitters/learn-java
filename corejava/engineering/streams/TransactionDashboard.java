package corejava.engineering.streams;

import java.util.List;

public class TransactionDashboard {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 2500, 1000, 5000, 2500,
                7500, 300, 9000, 5000, 1200);

        List<Integer> selectedTransactions = transactions.stream()
                .filter(amount -> amount >= 1000)
                .distinct()
                .sorted()
                .skip(2)
                .limit(3)
                .toList();

        System.out.println("Transaction amounts: ");
        selectedTransactions.forEach(System.out::println);

        System.out.println("Processing fees: ");
        selectedTransactions.stream()
                .map(amount -> amount * 0.02)
                .forEach(System.out::println);
    }
}
