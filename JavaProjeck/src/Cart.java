import java.util.ArrayList;
import java.util.List;

import lombok.NoArgsConstructor;

@NoArgsConstructor  // порожній конструктор Cart()
public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        Console.success("Tovar \"" + product.getName() + "\" dodano do koshyka.");
    }

    public void removeProduct(Product product) {
        if (products.remove(product)) {
            Console.success("Tovar \"" + product.getName() + "\" vydaleno z koshyka.");
        } else {
            Console.error("Tovar \"" + product.getName() + "\" vidsutniy u koshyku.");
        }
    }

    // Геттер вручну: повертаємо копію списку (захисне копіювання)
    public List<Product> getProducts() { return new ArrayList<>(products); }
    public boolean isEmpty() { return products.isEmpty(); }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) total += p.getPrice();
        return total;
    }

    public void clear() { products.clear(); }

    public void print() {
        if (products.isEmpty()) {
            Console.warning("Koshyk porozhniy.");
            return;
        }
        Console.subHeader("Vash koshyk");
        Console.line(72, Console.WHITE);
        System.out.printf("| %-3s | %-18s | %-18s | %10s |%n",
                "ID", "Nazva", "Kategoriya", "Tsina");
        Console.line(72, Console.WHITE);
        for (Product p : products) System.out.println(p.toTableRow());
        Console.line(72, Console.WHITE);
        System.out.printf("%sZahalna vartist: %.2f UAH%s%n",
                Console.BOLD + Console.GREEN, getTotalPrice(), Console.RESET);
        Console.line(72, Console.WHITE);
    }
}