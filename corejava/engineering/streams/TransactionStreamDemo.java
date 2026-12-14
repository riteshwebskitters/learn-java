package corejava.engineering.streams;

import java.util.List;

public class TransactionStreamDemo {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 1200, 300, 4500, 800, 7000);

        System.out.println("All transactions:");

        transactions.stream()
                .forEach(System.out::println);

        System.out.println("Transactions above 1000:");

        transactions.stream()
                .filter(amount -> amount > 1000)
                .forEach(System.out::println);
    }
}
