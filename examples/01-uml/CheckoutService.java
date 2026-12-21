import java.util.Objects;

public class CheckoutService {
    // Dependency: Cart hanya diterima lewat parameter, tidak disimpan sebagai field
    public long total(Cart cart) {
        return Objects.requireNonNull(cart, "Cart tidak boleh null").subtotal();
    }
}
