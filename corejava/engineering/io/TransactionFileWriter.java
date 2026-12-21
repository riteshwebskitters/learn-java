
package corejava.engineering.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class TransactionFileWriter {

    private static final Path FILE_PATH =
            Path.of("storage", "transactions.txt");

    // Write initial transactions (overwrite existing content)
    public static void initializeTransactions() throws IOException {

        Files.createDirectories(FILE_PATH.getParent());

        Files.writeString(
                FILE_PATH,
                "TXN1001,2500,SUCCESS" + System.lineSeparator()
                        + "TXN1002,5000,PENDING" + System.lineSeparator()
        );
    }

    // Append a new transaction
    public static void saveTransaction(String transaction)
            throws IOException {

        Files.writeString(
                FILE_PATH,
                transaction + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    // Read all transactions
    public static List<String> getAllTransactions()
            throws IOException {

        if (Files.notExists(FILE_PATH)) {
            return List.of();
        }

        return Files.readAllLines(FILE_PATH);
    }

    public static void main(String[] args) {

        try {

            // 1. Initialize with two transactions
            initializeTransactions();

            // 2. Append third transaction
            saveTransaction("TXN1003,7500,SUCCESS");

            // 3. Read all transactions
            List<String> transactions = getAllTransactions();

            // 4. Display transaction history
            System.out.println("Transaction History:");

            for (String transaction : transactions) {
                System.out.println(transaction);
            }

            System.out.println(
                    "Total Transactions: " + transactions.size()
            );

        } catch (IOException exception) {
            System.out.println(
                    "Repository error: " + exception.getMessage()
            );
        }
    }
}
