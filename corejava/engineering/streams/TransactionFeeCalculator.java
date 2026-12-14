package corejava.engineering.streams;

import java.util.List;

public class TransactionFeeCalculator {
    public static void main(String[] args) {

        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500
        );

        System.out.println("Transaction fees:");

        transactions.stream()
                .map(amount -> amount * 0.02)
                .forEach(System.out::println);
    }
}
