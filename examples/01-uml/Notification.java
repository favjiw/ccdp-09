public class Notification {
    // Protected (#): bisa diakses oleh subclass
    protected final String channel;

    public Notification(String channel) {
        this.channel = channel;
    }

    public String send(String message) {
        return "[" + channel + "] " + message;
    }
}
