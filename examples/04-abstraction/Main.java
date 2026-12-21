public class Main {
    public static void main(String[] args) {
        String recipient = "ani@example.com";
        long total = 70_000L;

        // Instance 1: OrderNotifier memakai EmailSender
        OrderNotifier emailNotifier = new OrderNotifier(new EmailSender());

        // Instance 2: OrderNotifier yang sama memakai fake InMemorySender
        InMemorySender fakeSender = new InMemorySender();
        OrderNotifier testNotifier = new OrderNotifier(fakeSender);

        System.out.println("=== Demo 04-abstraction ===");
        System.out.println("Tipe field di OrderNotifier : NotificationSender");
        System.out.println("Instance 1 objek runtime    : " + emailNotifier.runtimeSenderType());
        emailNotifier.notifyCheckout(recipient, total);

        System.out.println("Instance 2 objek runtime    : " + testNotifier.runtimeSenderType());
        testNotifier.notifyCheckout(recipient, total);

        // Verifikasi rekaman pada fake di memori
        check(1, fakeSender.sentMessages().size(), "Jumlah pesan terekam");
        check("ani@example.com: Pesanan berhasil, total Rp70000",
                fakeSender.sentMessages().get(0), "Isi pesan terekam");
        System.out.println("Rekaman InMemorySender      : " + fakeSender.sentMessages().get(0));
    }

    private static void check(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " -> expected: " + expected + ", actual: " + actual);
        }
    }
}
