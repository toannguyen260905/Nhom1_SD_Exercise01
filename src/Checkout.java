public final class Checkout {
    private final Order order;
    private DiscountStrategy strategy = new NoDiscount();

    public Checkout(Order order) {
        this.order = order;
    }

    public void setStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public long payable() {
        return strategy.payable(order.getTotal());
    }
}
