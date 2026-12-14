package corejava.engineering.streams;

import java.util.List;

public class UniqueTransactionIdFinder {
    public static void main(String[] args) {
        List<String> transactionIds = List.of(
                "TXN1001",
                "TXN1002",
                "TXN1001",
                "TXN1003",
                "TXN1002",
                "TXN1004",
                "TXN1001");

        System.out.println("Original transactionIds:");

        transactionIds.stream()
                .forEach(System.out::println);

        System.out.println("Unique transactionIds:");

        transactionIds.stream()
                .distinct()
                .forEach(System.out::println);

        long countIds = transactionIds.stream()
                .distinct()
                .count();

        System.out.println("Total Unique transactionIds: " + countIds);


        System.out.println("lowered case ids: ");
         transactionIds.stream()
                .map(String::toLowerCase)
                .forEach(System.out::println);
    }
}
