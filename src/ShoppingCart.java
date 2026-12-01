import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class ShoppingCart implements Order, Iterable<CartItem> {
    private final List<CartItem> items = new ArrayList<>();

    public void add(CartItem item) {
        items.add(item);
    }

    @Override
    public Iterator<CartItem> iterator() {
        return Collections.unmodifiableList(items).iterator();
    }

    @Override
    public long getTotal() {
        long total = 0;
        for (CartItem item : this) {
            total += item.getPrice();
        }
        return total;
    }
}
