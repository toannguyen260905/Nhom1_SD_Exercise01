import java.text.NumberFormat;
import java.util.Iterator;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400_000));
        studentCombo.add(new Product("Chuột", 200_000));

        ShoppingCart cart = new ShoppingCart();
        cart.add(new Product("Sách Design Patterns", 300_000));
        cart.add(new Product("Bút ký", 50_000));
        cart.add(studentCombo);

        System.out.println("Chi tiết giỏ hàng");
        Iterator<CartItem> iterator = cart.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            System.out.println("- " + item.getName() + ": " + money(item.getPrice()));
        }
        System.out.println("Tổng tiền gốc: " + money(cart.getTotal()));

        Order order = new ExpressDelivery(new GiftWrap(cart));
        System.out.println("Sau khi thêm dịch vụ: " + money(order.getTotal()));

        Checkout checkout = new Checkout(order);
        checkout.setStrategy(new PercentageDiscount(10));
        System.out.println("Thanh toán khi giảm 10%: " + money(checkout.payable()));

        checkout.setStrategy(new FixedDiscount(150_000, 0));
        System.out.println("Thanh toán khi giảm 150.000đ: " + money(checkout.payable()));
    }

    private static String money(long amount) {
        return NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN"))
                .format(amount) + "đ";
    }
}
