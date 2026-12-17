
package corejava.engineering.optional;

import java.util.List;
import java.util.Optional;

record Transaction(
        String transactionId,
        double amount,
        String status
) {}

public class TransactionOptionalService {

    // Find transaction by ID
    public static Optional<Transaction> findTransaction(
            List<Transaction> transactions,
            String transactionId) {

        return transactions.stream()
                .filter(transaction ->
                        transaction.transactionId()
                                .equals(transactionId))
                .findFirst();
    }

    // Find transaction only if amount exceeds 5000
    public static Optional<Transaction> findHighValueTransaction(
            List<Transaction> transactions,
            String transactionId) {

        return findTransaction(transactions, transactionId)
                .filter(transaction -> transaction.amount() > 5000);
    }

    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction("TXN1001", 2500, "SUCCESS"),
                new Transaction("TXN1002", 9000, "SUCCESS"),
                new Transaction("TXN1003", 4500, "PENDING")
        );

        // 1. Existing transaction
        Optional<Transaction> existingTransaction =
                findTransaction(transactions, "TXN1002");

        existingTransaction.ifPresentOrElse(
                transaction -> System.out.println(
                        "Transaction found: "
                                + transaction.transactionId()
                ),
                () -> System.out.println("Transaction not found")
        );

        // 2. Missing transaction
        Optional<Transaction> missingTransaction =
                findTransaction(transactions, "TXN9999");

        String missingResult = missingTransaction
                .map(Transaction::transactionId)
                .orElse("Transaction not found");

        System.out.println(missingResult);

        // 3. Existing transaction below threshold
        Optional<Transaction> lowValueTransaction =
                findHighValueTransaction(transactions, "TXN1003");

        System.out.println(
                "Low-value lookup result: "
                        + lowValueTransaction
        );

        // 4. High-value transaction
        Optional<Transaction> highValueTransaction =
                findHighValueTransaction(transactions, "TXN1002");

        highValueTransaction.ifPresentOrElse(
                transaction -> System.out.println(
                        "High-value transaction: "
                                + transaction.transactionId()
                                + " | Amount: "
                                + transaction.amount()
                ),
                () -> System.out.println(
                        "No qualifying high-value transaction"
                )
        );

        // 5. Extract transaction ID using map()
        String transactionId = existingTransaction
                .map(Transaction::transactionId)
                .orElse("UNKNOWN");

        System.out.println("Extracted ID: " + transactionId);
    }
}
