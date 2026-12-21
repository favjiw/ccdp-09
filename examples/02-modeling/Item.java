public class Item {
    private final String name;
    private final long price;

    public Item(String name, long price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama item wajib diisi");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif");
        }
        this.name = name;
        this.price = price;
    }

    public String name() {
        return name;
    }

    public long price() {
        return price;
    }
}
