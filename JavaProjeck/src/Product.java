import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter              // getId(), getName(), getPrice(), getDescription(), getCategory()
@Setter              // setPrice(...), setDescription(...) і т.д.
@AllArgsConstructor  // конструктор з усіма 5 полями
public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max - 1) + "...";
    }

    public String toTableRow() {
        return String.format("| %-3d | %-18s | %-18s | %10.2f UAH |",
                id, truncate(name, 18), truncate(category.getName(), 18), price);
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ") - " + price + " UAH [" + category.getName() + "]";
    }
}