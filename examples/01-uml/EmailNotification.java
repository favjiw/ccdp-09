// Inheritance / Generalization: EmailNotification extends Notification
public class EmailNotification extends Notification {
    private final String recipient;

    public EmailNotification(String recipient) {
        super("EMAIL");
        this.recipient = recipient;
    }

    @Override
    public String send(String message) {
        return "[" + channel + " -> " + recipient + "] " + message;
    }
}
