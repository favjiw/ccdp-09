// Realization: MemberDiscount implements DiscountStrategy
public class MemberDiscount implements DiscountStrategy {
    @Override
    public long apply(long subtotal) {
        return subtotal - (subtotal * 10 / 100);
    }
}
