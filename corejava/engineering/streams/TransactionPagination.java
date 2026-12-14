package corejava.engineering.streams;

import java.util.List;

public class TransactionPagination {

    public static void main(String[] args) {

        List<Integer> transactions = List.of(
                1000, 2000, 3000, 4000, 5000,
                6000, 7000, 8000, 9000, 10000
        );

        int pageSize = 3;

        // First three transactions
        System.out.println("First three transactions:");

        transactions.stream()
                .limit(3)
                .forEach(System.out::println);

        // Skip first four transactions
        System.out.println("After skipping four transactions:");

        transactions.stream()
                .skip(4)
                .forEach(System.out::println);

        // Page 2
        int pageNumber = 2;

        System.out.println("Page 2:");

        transactions.stream()
                .skip((pageNumber - 1) * pageSize)
                .limit(pageSize)
                .forEach(System.out::println);

        // Page 3
        pageNumber = 3;

        System.out.println("Page 3:");

        transactions.stream()
                .skip((pageNumber - 1) * pageSize)
                .limit(pageSize)
                .forEach(System.out::println);
    }
}