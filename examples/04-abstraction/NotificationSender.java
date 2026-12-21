// Kontrak abstraksi: service hanya bergantung pada operasi ini, bukan implementasi konkret
public interface NotificationSender {
    void send(String recipient, String message);
}
