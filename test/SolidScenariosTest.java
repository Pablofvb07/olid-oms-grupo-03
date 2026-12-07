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

        // LSP: both payment types honor the same contract (order without discount)
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment payment : payments) {
            long collected = payment.pay(10000);
            check("LSP contract " + payment.getClass().getSimpleName(),
                    collected >= 0 && collected <= 10000);
        }
        OrderService service = new OrderService();
        Order immediate = new Order("P1", 10000, "OTHER");
        Order deferred = new Order("P2", 10000, "OTHER");
        check("LSP CreditCardPayment collects 10000",
                service.processOrder(immediate, new CreditCardPayment()) == 10000);
        check("LSP DeferredPayment collects 0",
                service.processOrder(deferred, new DeferredPayment()) == 0);
        check("LSP immediate order stored", service.findOrder("P1") == immediate);
        check("LSP deferred order stored", service.findOrder("P2") == deferred);

        System.out.println("Passed: " + passed);
    }
}