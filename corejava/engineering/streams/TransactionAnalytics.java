package corejava.engineering.streams;

import java.util.List;

public class TransactionAnalytics {
    public static void main(String[] args) {
        List<Integer> transactions = List.of(
                1000, 2500, 5000, 7500, 9000);

        int total = transactions.stream()
                .reduce(0, (subtotal, amount) -> subtotal + amount);

        System.out.println("Total: " + total);

        int totalFiltered = transactions.stream().filter(amount -> amount > 3000).reduce(0,
                (subtotal, amount) -> subtotal + amount);
        System.out.println("Total with filtered: " + totalFiltered);
        int totalProduct = transactions.stream().reduce(1, (subtotal, amount) -> subtotal * amount);
        System.out.println("Total product: " + totalProduct);
    }
}
