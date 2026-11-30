package corejava.engineering.collection.collectionFrameworks;

public class TransactionRecord {
    private String transactionId;
    private double amount;
    private double fee;
    private double remainingBalance;

    public TransactionRecord(
            String transactionId,
            double amount,
            double fee,
            double remainingBalance) {

        this.transactionId = transactionId;
        this.amount = amount;
        this.fee = fee;
        this.remainingBalance = remainingBalance;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
                "\nAmount: " + amount +
                "\nFee: " + fee +
                "\nRemaining Balance: " + remainingBalance;
    }
}
