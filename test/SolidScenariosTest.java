public class SolidScenariosTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        // OCP: discount scenarios (10000 cents = $100)
        DiscountCalculator calculator = new DiscountCalculator();
        check("OCP REGULAR 5%", calculator.finalAmount(new Order("S1", 10000, "REGULAR")) == 9500);
        check("OCP PREMIUM 10%", calculator.finalAmount(new Order("S2", 10000, "PREMIUM")) == 9000);
        check("OCP OTHER 0%", calculator.finalAmount(new Order("S3", 10000, "OTHER")) == 10000);
        check("OCP VIP 20%", calculator.finalAmount(new Order("S4", 10000, "VIP")) == 8000);

        System.out.println("Passed: " + passed);
    }
}