package corejava.engineering.debugging;

public class TransactionDebugger {

    public static double calculateFee(double amount) {
        double fee = amount * 0.02;
        return fee;
    }

    public static double processWithdrawal(
            double balance,
            double withdrawalAmount) {

        double fee = calculateFee(withdrawalAmount);

        double remainingBalance = balance - withdrawalAmount - fee;

        return remainingBalance;
    }

    public static void main(String[] args) {

        double balance = 10000;
        double withdrawalAmount = 2500;

        double remainingBalance = processWithdrawal(balance, withdrawalAmount);

        System.out.println(
                "Remaining Balance: " + remainingBalance);
    }
}
