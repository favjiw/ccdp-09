import java.util.ArrayList;
import java.util.List;

// Berubah dari List<Item> menjadi List<CartLine> agar tiap baris keranjang punya kuantitas sendiri
public class Cart {
    private final List<CartLine> lines = new ArrayList<>();

    public void add(Item item, int quantity) {
        lines.add(new CartLine(item, quantity));
    }

    public List<CartLine> lines() {
        return List.copyOf(lines);
    }

    public long subtotal() {
        long sum = 0;
        for (CartLine line : lines) {
            sum += line.lineTotal();
        }
        return sum;
    }
}
