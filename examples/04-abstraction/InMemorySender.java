import java.util.ArrayList;
import java.util.List;

// Implementasi 2 (fake di memori): merekam pesan untuk verifikasi otomatis
public class InMemorySender implements NotificationSender {
    private final List<String> sentMessages = new ArrayList<>();

    @Override
    public void send(String recipient, String message) {
        sentMessages.add(recipient + ": " + message);
    }

    public List<String> sentMessages() {
        return List.copyOf(sentMessages);
    }
}
