import java.util.Objects;

public class OrderNotifier {
    // Tipe field adalah interface (kontrak), bukan implementasi konkret
    private final NotificationSender sender;

    // Constructor injection: pemanggil memasok implementasi yang diinginkan
    public OrderNotifier(NotificationSender sender) {
        this.sender = Objects.requireNonNull(sender, "Sender tidak boleh null");
    }

    public void notifyCheckout(String recipient, long total) {
        sender.send(recipient, "Pesanan berhasil, total Rp" + total);
    }

    public String runtimeSenderType() {
        return sender.getClass().getSimpleName();
    }
}
