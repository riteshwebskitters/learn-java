package corejava.engineering.streams;

import java.util.List;

public class TransactionValidator {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500, 9000);

        boolean hasHighValueTransaction = transactions.stream()
                .anyMatch(amount -> amount > 8000);

        System.out.println("Has transaction above 8000: " + hasHighValueTransaction);

        boolean allTransactionsValid = transactions.stream()
                .allMatch(amount -> amount > 0);

        System.out.println("All transactions valid: " + allTransactionsValid);

        boolean noNegativeTransactions = transactions.stream()
                .noneMatch(amount -> amount < 500);

        System.out.println("No transaction below 500: " + noNegativeTransactions);
    }
}
