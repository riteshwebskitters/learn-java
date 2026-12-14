package corejava.engineering.streams;

import java.util.List;

public class HighValueTransactionFinder {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 2500, 1200, 800, 5000,
                300, 7500, 1500, 900);

        System.out.println("All transactions:");

        transactions.stream().forEach(System.out::println);

        System.out.println("Transactions above 1000:");
        transactions.stream().filter(amount -> amount > 1000).forEach(System.out::println);

        long transactionCount = transactions.stream()
        .filter(amount -> amount > 1000)
        .count();


        System.out.println("Total transactions: " + transactionCount);

    }
}
