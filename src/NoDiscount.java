public final class NoDiscount implements DiscountStrategy {
    @Override
    public long payable(long total) {
        return total;
    }
}
