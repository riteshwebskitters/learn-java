package corejava.engineering.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileBasicsDemo {

    public static void basicDemo() {
        Path directory = Path.of("data");
        Path filePath = directory.resolve("transactions.txt");

        try {

            // 1. Check whether directory exists
            if (Files.notExists(directory)) {
                Files.createDirectories(directory);
                System.out.println("Directory created.");
            }

            // 2. Check whether file exists
            if (Files.notExists(filePath)) {
                Files.createFile(filePath);
                System.out.println("File created.");
            } else {
                System.out.println("File already exists.");
            }

            // 3. Check file properties
            System.out.println("File exists: " + Files.exists(filePath));
            System.out.println("Is regular file: " + Files.isRegularFile(filePath));
            System.out.println("Is directory: " + Files.isDirectory(directory));

            // 4. Get file information
            System.out.println("File name: " + filePath.getFileName());
            System.out.println("Absolute path: " + filePath.toAbsolutePath());

        } catch (IOException exception) {
            System.out.println("File operation failed: " + exception.getMessage());
        }
    }

    public static void readAndWriteFile() {
        Path filePath = Path.of("storage", "transactions.txt");

        // String transaction = "TXN1001,2500,SUCCESS";

        try {
            // Files.writeString(filePath, transaction);

            // String content = Files.readString(filePath);

            // System.out.println("Transaction saved successfully.");

            // System.out.println("Transaction Data:");
            // System.out.println(content);

            // read all files
            List<String> txns = Files.readAllLines(filePath);

            // String newTransaction = "TXN1010,5000,PENDING";

            // Files.writeString(
            // filePath,
            // newTransaction + System.lineSeparator(),
            // StandardOpenOption.CREATE,
            // StandardOpenOption.APPEND);

            // System.out.println("New transaction appended.");

            for (String txn : txns) {
                System.out.println(txn);
            }

            System.out.println("Total transactions: " + txns.size());

        } catch (IOException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static final Path FILE_PATH = Path.of("storage", "transactions.txt");

    public static void saveTransaction(String transaction)
            throws IOException {

        Files.createDirectories(FILE_PATH.getParent());

        Files.writeString(
                FILE_PATH,
                transaction + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }

    public static List<String> getAllTransactions()
            throws IOException {

        if (Files.notExists(FILE_PATH)) {
            return List.of();
        }

        return Files.readAllLines(FILE_PATH);
    }

    public static void main(String[] args) {
        try {
            saveTransaction("TXN1001,2500,SUCCESS");
            saveTransaction("TXN1002,5000,PENDING");
            saveTransaction("TXN1003,1500,FAILED");

            List<String> transactions = getAllTransactions();

            System.out.println("Transaction History:");

            for (String transaction : transactions) {
                System.out.println(transaction);
            }

            System.out.println("Total: " + transactions.size());

        } catch (IOException exception) {
            System.out.println("Repository error: " + exception.getMessage());
        }
    }
}
