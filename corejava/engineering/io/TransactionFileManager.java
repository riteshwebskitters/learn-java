package corejava.engineering.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TransactionFileManager {
    public static void main(String[] args) {
        Path directory = Path.of("storage");
        Path filePath = directory.resolve("transaction-history.txt");

        try {

            if (Files.notExists(directory)) {
                Files.createDirectories(directory);
                System.out.println("Directory created.");
            }

            if (Files.notExists(filePath)) {
                Files.createFile(filePath);
                System.out.println("File created.");
            } else {
                System.out.println("File already exists.");
            }

            System.out.println("File exists: " + Files.exists(filePath));
            System.out.println("Is regular file: " + Files.isRegularFile(filePath));

            System.out.println("File name: " + filePath.getFileName());
            System.out.println("Absolute path: " + filePath.toAbsolutePath());

            boolean deleted = Files.deleteIfExists(filePath);
            if (deleted) {
                System.out.println("File deleted successfully.");
            } else {
                System.out.println("File does not exist.");
            }

        } catch (IOException exception) {
            System.out.println("Something went wrong!!! " + exception.getMessage());
        }
    }
}
