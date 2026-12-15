package corejava.engineering.streams;

import java.util.List;

public class TransactionFinder {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                500, 1000, 2500, 5000, 7500, 9000);

        Integer firstHighValueTransaction = transactions.stream()
                .filter(amount -> amount > 3000)
                .findFirst()
                .orElse(0);

        System.out.println(firstHighValueTransaction);

        Integer transaction = transactions.stream()
                .filter(amount -> amount > 7000)
                .findAny()
                .orElse(0);

        System.out.println(transaction);

        Integer firstTransaction = transactions.stream()
                .filter(amount -> amount > 10000)
                .findFirst()
                .orElse(-1);

        System.out.println(firstTransaction);
    }
}
