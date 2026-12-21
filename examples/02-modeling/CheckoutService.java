import java.util.Objects;

// Tidak berubah: tetap bergantung pada Cart.subtotal()
public class CheckoutService {
    public long total(Cart cart) {
        return Objects.requireNonNull(cart, "Cart tidak boleh null").subtotal();
    }
}
