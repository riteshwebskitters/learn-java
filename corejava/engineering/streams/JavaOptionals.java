package corejava.engineering.streams;

import java.util.Optional;

public class JavaOptionals {
    public static void main(String[] args) {
        Optional<String> transactionId = Optional.of("TXN1001");

        String reference = null;
        Optional<String> transactionReference = Optional.ofNullable(reference);

        Optional<String> emptyTransaction = Optional.empty();

        System.out.println(transactionId.isPresent());
        System.out.println(transactionId.isEmpty());
        System.out.println(transactionReference);
        System.out.println(emptyTransaction);

        transactionId.ifPresent(id -> System.out.println("Found: " + id));

        // orElse()
        Optional<String> status = Optional.empty();

        String result = status.orElse("NOT_FOUND");

        System.out.println(result);

        // orElseGet()

        String res = status.orElseGet(() -> {
            System.out.println("Generating fallback...");
            return "NOT_FOUND";
        });
        System.out.println(res);

        // orElseThrow()

        // String result3 = status.orElseThrow(() -> new IllegalArgumentException("Argument not found"));

        // System.out.println(result3);

        // transforming values with map

        Optional<String> formattedId = transactionId.map(String::toLowerCase);

        System.out.println(formattedId.orElse("UNKNOWN"));

    }
}
