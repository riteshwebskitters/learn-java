
package corejava.engineering.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionFileRepository {

    private static final Path FILE_PATH =
            Path.of("storage", "buffered-transactions.txt");

    // Save transaction by appending it to the file
    public static void saveTransaction(String transaction)
            throws IOException {

        Files.createDirectories(FILE_PATH.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(
                FILE_PATH,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            writer.write(transaction);
            writer.newLine();
        }
    }

    // Read and return all transactions
    public static List<String> getAllTransactions()
            throws IOException {

        List<String> transactions = new ArrayList<>();

        if (Files.notExists(FILE_PATH)) {
            return transactions;
        }

        try (BufferedReader reader =
                     Files.newBufferedReader(FILE_PATH)) {

            String line;

            while ((line = reader.readLine()) != null) {
                transactions.add(line);
            }
        }

        return transactions;
    }

    // Count all transactions
    public static int countTransactions() throws IOException {

        return getAllTransactions().size();
    }

    // Find transaction by ID
    public static Optional<String> findTransaction(String transactionId)
            throws IOException {

        try (BufferedReader reader =
                     Files.newBufferedReader(FILE_PATH)) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith(transactionId + ",")) {
                    return Optional.of(line);
                }
            }
        } catch (java.nio.file.NoSuchFileException exception) {
            return Optional.empty();
        }

        return Optional.empty();
    }

    public static void main(String[] args) {

        try {

            // 1. Save transactions
            saveTransaction("TXN1001,2500,SUCCESS");
            saveTransaction("TXN1002,5000,PENDING");
            saveTransaction("TXN1003,7500,SUCCESS");
            saveTransaction("TXN1004,1200,FAILED");

            // 2. Display transaction history
            System.out.println("Transaction History:");

            List<String> transactions = getAllTransactions();

            for (String transaction : transactions) {
                System.out.println(transaction);
            }

            // 3. Count transactions
            System.out.println(
                    "\nTotal Transactions: " + countTransactions()
            );

            // 4. Find existing transaction
            System.out.println("\nSearching TXN1003:");

            Optional<String> existingTransaction =
                    findTransaction("TXN1003");

            existingTransaction.ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("Transaction not found.")
            );

            // 5. Find missing transaction
            System.out.println("\nSearching TXN9999:");

            Optional<String> missingTransaction =
                    findTransaction("TXN9999");

            missingTransaction.ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("Transaction not found.")
            );

        } catch (IOException exception) {
            System.out.println(
                    "Repository error: " + exception.getMessage()
            );
        }
    }
}
