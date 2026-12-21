import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cart {
    // Association (1..*): Cart menyimpan daftar Item sebagai field
    private final List<Item> items = new ArrayList<>();

    public Cart(Item firstItem) {
        add(firstItem);
    }

    public void add(Item item) {
        items.add(Objects.requireNonNull(item, "Item tidak boleh null"));
    }

    public List<Item> items() {
        return List.copyOf(items);
    }

    public long subtotal() {
        long sum = 0;
        for (Item item : items) {
            sum += item.price();
        }
        return sum;
    }
}
