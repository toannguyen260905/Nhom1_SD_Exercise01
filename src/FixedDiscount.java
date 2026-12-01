public final class FixedDiscount implements DiscountStrategy {
    private final long amount;
    private final long minimumTotal;

    public FixedDiscount(long amount, long minimumTotal) {
        if (amount < 0 || minimumTotal < 0) {
            throw new IllegalArgumentException("Mức giảm và ngưỡng đơn phải không âm.");
        }
        this.amount = amount;
        this.minimumTotal = minimumTotal;
    }

    @Override
    public long payable(long total) {
        return total < minimumTotal ? total : Math.max(0, total - amount);
    }
}
