public final class GiftWrap extends ServiceDecorator {
    public GiftWrap(Order order) {
        super(order, 20_000);
    }
}
