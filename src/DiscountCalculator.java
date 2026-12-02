import java.util.HashMap;
import java.util.Map;

public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();
    private final DiscountPolicy defaultPolicy = new PercentageDiscountPolicy(0);

    public DiscountCalculator() {
        registerPolicy("REGULAR", new PercentageDiscountPolicy(5));
        registerPolicy("PREMIUM", new PercentageDiscountPolicy(10));
        registerPolicy("VIP", new VipDiscountPolicy());
    }

    public void registerPolicy(String customerType, DiscountPolicy policy) {
        policies.put(customerType, policy);
    }

    public long finalAmount(Order order) {
        DiscountPolicy policy = policies.getOrDefault(order.getCustomerType(), defaultPolicy);
        return policy.finalAmount(order);
    }
}
