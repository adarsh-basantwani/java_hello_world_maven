public final class DiscountTest {
    public static void main(String[] args) {
        if (Discount.total(100, 10) != 90) {
            System.out.println("::error file=demo/Discount.java,line=3,title=Incorrect discount::Expected 90 after a discount of 10");
            throw new AssertionError("The discount must be subtracted from the price");
        }
        System.out.println("PASS: discount applied correctly");
    }
}
