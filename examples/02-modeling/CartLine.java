import java.util.Objects;

// Class baru akibat requirement kuantitas: memisahkan produk (Item) dari jumlah beli di keranjang
public class CartLine {
    private final Item item;
    private final int quantity;

    public CartLine(Item item, int quantity) {
        this.item = Objects.requireNonNull(item, "Item tidak boleh null");
        if (quantity < 1) {
            throw new IllegalArgumentException("Kuantitas minimal 1");
        }
        this.quantity = quantity;
    }

    public Item item() {
        return item;
    }

    public int quantity() {
        return quantity;
    }

    public long lineTotal() {
        return item.price() * quantity;
    }
}
