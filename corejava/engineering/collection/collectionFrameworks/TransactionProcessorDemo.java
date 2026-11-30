package corejava.engineering.collection.collectionFrameworks;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TransactionProcessorDemo {
    public static void main(String[] args) {

        double walletBalance = 10000.0;
        double transactionAmount = 2500.0;

        // 1. Validate transaction amount
        Predicate<Double> isValidAmount = amount -> amount > 0;

        // 2. Calculate processing fee (2%)
        Function<Double, Double> calculateFee = amount -> amount * 0.02;

        // 3. Check sufficient balance
        BiPredicate<Double, Double> hasSufficientBalance = (balance, totalAmount) -> balance >= totalAmount;

        // 4. Calculate remaining balance
        BiFunction<Double, Double, Double> calculateRemainingBalance = (balance, totalAmount) -> balance - totalAmount;

        // 5. Generate transaction ID
        Supplier<String> generateTransactionId = () -> "TXN-" + System.currentTimeMillis();

        // 6. Create transaction record
        Function<Object[], TransactionRecord> createTransactionRecord = data -> new TransactionRecord(
                (String) data[0],
                (double) data[1],
                (double) data[2],
                (double) data[3]);

        // 7. Log transaction
        Consumer<TransactionRecord> transactionLogger = System.out::println;

        // ==============================
        // TRANSACTION PROCESSING
        // ==============================

        if (!isValidAmount.test(transactionAmount)) {

            System.out.println("Transaction rejected: Invalid amount");

        } else {

            double fee = calculateFee.apply(transactionAmount);

            double totalAmount = transactionAmount + fee;

            if (!hasSufficientBalance.test(walletBalance, totalAmount)) {

                System.out.println("Transaction rejected: Insufficient balance");

            } else {

                double remainingBalance = calculateRemainingBalance.apply(walletBalance, totalAmount);

                String transactionId = generateTransactionId.get();

                TransactionRecord record = createTransactionRecord.apply(
                        new Object[] {
                                transactionId,
                                transactionAmount,
                                fee,
                                remainingBalance
                        });

                transactionLogger.accept(record);
            }
        }
    }
}
