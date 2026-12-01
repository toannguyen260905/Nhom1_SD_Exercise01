import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PercentageDiscount implements DiscountStrategy {
    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Phần trăm phải từ 0 đến 100.");
        }
        this.percent = percent;
    }

    @Override
    public long payable(long total) {
        return BigDecimal.valueOf(total)
                .multiply(BigDecimal.valueOf(100 - percent))
                .movePointLeft(2)
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
    }
}
