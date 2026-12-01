public final class ExpressDelivery extends ServiceDecorator {
    public ExpressDelivery(Order order) {
        super(order, 30_000);
    }
}
