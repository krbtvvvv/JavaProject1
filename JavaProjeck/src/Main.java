import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static final Scanner scanner = new Scanner(System.in);
    static final List<Order> orderHistory = new ArrayList<>();

    static final Category electronics = new Category(1, "Elektronika");
    static final Category smartphones = new Category(2, "Smartfony");
    static final Category accessories = new Category(3, "Aksesuary");

    static final Product[] allProducts = {
            new Product(1, "Noutbuk",    19999.99, "Dlia roboty ta ihor",        electronics),
            new Product(2, "Smartfon",   12999.50, "Velykyi ekran, avtonomnyi",  smartphones),
            new Product(3, "Navushnyky",  2499.00, "Bezdrotovi, shumozahlushennia", accessories),
            new Product(4, "Planshet",    8999.00, "10-diuimovyi ekran",         electronics),
            new Product(5, "Chokhol",      499.00, "Zakhysnyi chokhol",          accessories)
    };

    static final Cart cart = new Cart();

    public static void main(String[] args) {
        Console.clear();
        Console.header("INTERNET-MAGAZYN \"JAVA SHOP\"");
        Console.info("Laskavo prosymo! Oberit diyu z menu.");

        while (true) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1: showProducts();   break;
                case 2: addToCart();      break;
                case 3: cart.print();     break;
                case 4: removeFromCart(); break;
                case 5: makeOrder();      break;
                case 6: showHistory();    break;
                case 7: searchProducts(); break;
                case 0:
                    Console.info("Diakuiemo! Do pobachennia!");
                    return;
                default:
                    Console.error("Nevidoma opciya. Sprobuyte shche raz.");
            }
            pause();
        }
    }

    static void printMenu() {
        Console.subHeader("HOLOVNE MENU");
        Console.menuItem(1, "Perehlianuty spysok tovariv");
        Console.menuItem(2, "Dodaty tovar do koshyka");
        Console.menuItem(3, "Perehlianuty koshyk");
        Console.menuItem(4, "Vydalyty tovar z koshyka");
        Console.menuItem(5, "Oformyty zamovlennya");
        Console.menuItem(6, "Istoriya zamovlen");
        Console.menuItem(7, "Poshuk tovariv");
        Console.menuItem(0, "Vykhid");
        System.out.print(Console.BOLD + "Vash vybir: " + Console.RESET);
    }

    static void showProducts() {
        Console.subHeader("SPYSOK TOVARIV");
        Console.line(72, Console.WHITE);
        System.out.printf("| %-3s | %-18s | %-18s | %10s |%n",
                "ID", "Nazva", "Kategoriya", "Tsina");
        Console.line(72, Console.WHITE);
        for (Product p : allProducts) System.out.println(p.toTableRow());
        Console.line(72, Console.WHITE);
        Console.info("Shchob dodaty tovar - oberit punkt 2.");
    }

    static void addToCart() {
        System.out.print("Vvedit ID tovaru: ");
        Product p = findById(readInt());
        if (p == null) { Console.error("Tovar ne znadeno."); return; }
        cart.addProduct(p);
    }

    static void removeFromCart() {
        if (cart.isEmpty()) { Console.warning("Koshyk porozhniy."); return; }
        cart.print();
        System.out.print("Vvedit ID dlia vydalennia: ");
        Product p = findById(readInt());
        if (p == null || !cart.getProducts().contains(p)) {
            Console.error("Tovaru nemaye u koshyku.");
            return;
        }
        cart.removeProduct(p);
    }

    static void makeOrder() {
        if (cart.isEmpty()) { Console.warning("Koshyk porozhniy."); return; }
        Order order = new Order(cart);
        orderHistory.add(order);
        order.print();
        cart.clear();
        Console.success("Zamovlennya uspishno oformleno!");
    }

    static void showHistory() {
        if (orderHistory.isEmpty()) { Console.warning("Istoriya porozhnia."); return; }
        Console.subHeader("ISTORIYA ZAMOVLEN (" + orderHistory.size() + ")");
        for (Order o : orderHistory) o.print();
    }

    static void searchProducts() {
        System.out.print("Vvedit zapyt: ");
        String q = scanner.nextLine().toLowerCase();
        if (q.trim().isEmpty()) { Console.warning("Porozhniy zapyt."); return; }
        Console.subHeader("REZULTATY POSHUKU: \"" + q + "\"");
        Console.line(72, Console.WHITE);
        boolean found = false;
        for (Product p : allProducts) {
            if (p.getName().toLowerCase().contains(q)
                    || p.getCategory().getName().toLowerCase().contains(q)) {
                System.out.println(p.toTableRow());
                found = true;
            }
        }
        Console.line(72, Console.WHITE);
        if (!found) Console.warning("Nichoho ne znadeno.");
    }

    static Product findById(int id) {
        for (Product p : allProducts) if (p.getId() == id) return p;
        return null;
    }

    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                Console.error("Bud laska, vvedit chyslo.");
                System.out.print("Sprobuyte shche: ");
            }
        }
    }

    static void pause() {
        System.out.print(Console.CYAN + "\nNatisnit Enter..." + Console.RESET);
        scanner.nextLine();
        Console.clear();
    }
}