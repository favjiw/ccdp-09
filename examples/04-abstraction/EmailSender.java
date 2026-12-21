// Implementasi 1: simulasi pengiriman email ke konsol
public class EmailSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[EMAIL -> " + recipient + "] " + message);
    }
}
