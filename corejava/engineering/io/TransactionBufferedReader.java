package corejava.engineering.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TransactionBufferedReader {
    private static final Path FILE_PATH = Path.of("storage", "transactions.txt");
    BufferedReader reader = null;

    public static void main(String[] args) {

        try (BufferedReader reader = Files.newBufferedReader(FILE_PATH)) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException exception) {
            System.out.println("File reading error: " + exception.getMessage());
        } 
    }
}
