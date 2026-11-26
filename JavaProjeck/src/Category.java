import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter              // Lombok створює getId() і getName()
@AllArgsConstructor  // Lombok створює конструктор Category(int id, String name)
public class Category {
    private int id;
    private String name;

    @Override
    public String toString() { return name; }
}