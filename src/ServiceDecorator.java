public abstract class ServiceDecorator implements Order {
    private final Order order;
    private final long fee;

    protected ServiceDecorator(Order order, long fee) {
        this.order = order;
        this.fee = fee;
    }

    @Override
    public long getTotal() {
        return order.getTotal() + fee;
    }
}
