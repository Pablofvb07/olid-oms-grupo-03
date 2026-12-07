import java.util.HashMap;
import java.util.Map;

public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();

    public DiscountCalculator() {
        register("REGULAR", new PercentageDiscount(5));
        register("PREMIUM", new PercentageDiscount(10));
        register("VIP", new PercentageDiscount(20));
    }

    public void register(String customerType, DiscountPolicy policy) {
        policies.put(customerType, policy);
    }

    public long finalAmount(Order order) {
        DiscountPolicy policy = policies.get(order.getCustomerType());
        if (policy == null) {
            return order.getTotalCents(); // OTHER or unknown types: no discount
        }
        return policy.apply(order.getTotalCents());
    }
}