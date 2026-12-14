package corejava.engineering.streams;

import java.util.Comparator;
import java.util.List;

public class TransactionSorter {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                5000, 1200, 7500, 300, 2500, 9000, 1500);

        System.out.println("Natural order: " + transactions);

        System.out.println("ascending Order: ");
        transactions.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("descending Order: ");
        transactions.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        System.out.println("filtered with sorted ascending Order: ");
        transactions.stream().filter(amount -> amount > 1000)
                .sorted()
                .forEach(System.out::println);
    }
}
