public final class DiscountTest {
    public static void main(String[] args) {
        if (Discount.total(100, 0) != 100) {
            throw new AssertionError("A zero discount must leave the price unchanged");
        }
        System.out.println("PASS: price with no discount");
    }
}
