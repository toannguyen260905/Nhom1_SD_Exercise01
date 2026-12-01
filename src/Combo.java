import java.util.ArrayList;
import java.util.List;

public final class Combo implements CartItem {
    private final String name;
    private final List<CartItem> items = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(CartItem item) {
        items.add(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
