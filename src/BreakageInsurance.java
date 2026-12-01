public final class BreakageInsurance extends ServiceDecorator {
    public BreakageInsurance(Order order) {
        super(order, 50_000);
    }
}
