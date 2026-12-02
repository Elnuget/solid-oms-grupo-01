public class PercentageDiscountPolicy implements DiscountPolicy {
    private final int percentage;

    public PercentageDiscountPolicy(int percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid discount percentage: " + percentage);
        }
        this.percentage = percentage;
    }

    @Override
    public long finalAmount(Order order) {
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
