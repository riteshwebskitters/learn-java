
package corejava.engineering.io;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class TransactionBufferedWriter {

    private static final Path FILE_PATH =
            Path.of("storage", "buffered-transactions.txt");

    public static void main(String[] args) {

        try {
            Files.createDirectories(FILE_PATH.getParent());

            try (BufferedWriter writer =
                         Files.newBufferedWriter(
                                 FILE_PATH,
                                 StandardOpenOption.CREATE,
                                 StandardOpenOption.TRUNCATE_EXISTING)) {

                writer.write("TXN1001,2500,SUCCESS");
                writer.newLine();

                writer.write("TXN1002,5000,PENDING");
                writer.newLine();

                writer.write("TXN1003,7500,SUCCESS");
                writer.newLine();
            }

            System.out.println("Transactions saved successfully.");

        } catch (IOException exception) {
            System.out.println(
                    "File writing error: " + exception.getMessage()
            );
        }
    }
}
