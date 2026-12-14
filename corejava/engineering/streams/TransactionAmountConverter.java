package corejava.engineering.streams;

import java.util.List;

public class TransactionAmountConverter {
    public static void main(String[] args) {

        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500);

        System.out.println("Amounts in paise :");

        transactions.stream()
                .map(amount -> amount * 100)
                .forEach(System.out::println);




        System.out.println("Processing fees :");
        transactions.stream()
                .map(amount -> amount * 0.02)
                .forEach(System.out::println);
    }
}
