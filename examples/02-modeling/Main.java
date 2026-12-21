public class Main {
    public static void main(String[] args) {
        // Produk yang sama bisa dipakai ulang di banyak keranjang tanpa membawa kuantitas
        Item buku = new Item("Buku", 20_000);
        Item pulpen = new Item("Pulpen", 30_000);

        CheckoutService checkout = new CheckoutService();

        // Kasus model awal (tanpa kuantitas -> 1 unit per item)
        Cart initialCart = new Cart();
        initialCart.add(buku, 1);
        initialCart.add(pulpen, 1);
        long initialTotal = checkout.total(initialCart);
        check(50_000L, initialTotal, "Model awal (1x Rp20.000 + 1x Rp30.000)");

        // Kasus sesudah requirement kuantitas (2x Rp20.000 + 1x Rp30.000 = Rp70.000)
        Cart quantityCart = new Cart();
        quantityCart.add(buku, 2);
        quantityCart.add(pulpen, 1);
        long updatedTotal = checkout.total(quantityCart);
        check(70_000L, updatedTotal, "Model dengan CartLine (2x Rp20.000 + 1x Rp30.000)");

        System.out.println("=== Demo 02-modeling ===");
        System.out.println("Model awal (1 Buku + 1 Pulpen)      : Rp" + initialTotal);
        System.out.println("Setelah kuantitas (2 Buku + 1 Pulpen): Rp" + updatedTotal);
        System.out.println("Jalur kalkulasi: CheckoutService.total -> Cart.subtotal -> CartLine.lineTotal -> Item.price");
        for (CartLine line : quantityCart.lines()) {
            System.out.println("  - " + line.item().name() + " x" + line.quantity()
                    + " @ Rp" + line.item().price() + " = Rp" + line.lineTotal());
        }
    }

    private static void check(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " -> expected: " + expected + ", actual: " + actual);
        }
    }
}
