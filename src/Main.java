public class Main {
    public static void main(String[] args) {
        OrderRepository repository = new MemoryOrderRepository();
        OrderService service = new OrderService(repository);
        service.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment());
        service.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment());
        service.processOrder(new Order("A03", 10000, "VIP"), new CreditCardPayment());
    }
}
