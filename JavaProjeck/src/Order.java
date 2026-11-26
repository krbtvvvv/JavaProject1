import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

@Getter  // getNumber(), getProducts(), getTotalPrice(), getStatus()
public class Order {
    private static int counter = 1;

    private int number;
    private List<Product> products;
    private double totalPrice;
    private String status;

    // Конструктор вручну, бо в ньому є логіка (лічильник, копія кошика)
    public Order(Cart cart) {
        this.number = counter++;
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Nove";
    }

    public void print() {
        Console.subHeader("Zamovlennya #" + number);
        Console.line(72, Console.WHITE);
        System.out.printf("| %-3s | %-18s | %-18s | %10s |%n",
                "ID", "Nazva", "Kategoriya", "Tsina");
        Console.line(72, Console.WHITE);
        for (Product p : products) System.out.println(p.toTableRow());
        Console.line(72, Console.WHITE);
        System.out.printf("%sSuma: %.2f UAH%s%n",
                Console.BOLD + Console.GREEN, totalPrice, Console.RESET);
        System.out.printf("%sStatus: %s%s%n",
                Console.BOLD + Console.PURPLE, status, Console.RESET);
        Console.line(72, Console.WHITE);
    }
}