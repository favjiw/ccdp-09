public class Main {
    public static void main(String[] args) {
        // 1. Association (1..*): Cart menyimpan List<Item>
        Cart cart = new Cart(new Item("Buku", 20_000));
        cart.add(new Item("Pulpen", 30_000));

        // 2. Dependency: CheckoutService menerima Cart lewat parameter
        CheckoutService checkout = new CheckoutService();
        long subtotal = checkout.total(cart);
        check(50_000L, subtotal, "Subtotal 2 item (Rp20.000 + Rp30.000)");

        // 3. Realization: MemberDiscount implements DiscountStrategy
        DiscountStrategy discount = new MemberDiscount();
        long afterDiscount = discount.apply(subtotal);
        check(45_000L, afterDiscount, "MemberDiscount 10% dari Rp50.000");

        // 4. Inheritance: EmailNotification extends Notification
        Notification notification = new EmailNotification("user@example.com");
        String log = notification.send("Total belanja: Rp" + afterDiscount);
        check("[EMAIL -> user@example.com] Total belanja: Rp45000", log, "Notifikasi email");

        System.out.println("=== Demo 01-uml ===");
        System.out.println("Items di Cart (Association 1..*): " + cart.items().size());
        System.out.println("Subtotal (Dependency)           : Rp" + subtotal);
        System.out.println("Setelah diskon (Realization)    : Rp" + afterDiscount);
        System.out.println("Notifikasi (Inheritance)        : " + log);
    }

    private static void check(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " -> expected: " + expected + ", actual: " + actual);
        }
    }
}
