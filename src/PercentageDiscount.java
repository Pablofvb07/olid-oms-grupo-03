public class PercentageDiscount implements DiscountPolicy {
    private final int percentage;

    public PercentageDiscount(int percentage) {
        if (percentage < 0 || percentage > 100)
            throw new IllegalArgumentException("Invalid percentage");
        this.percentage = percentage;
    }

    @Override
    public long apply(long totalCents) {
        return totalCents - totalCents * percentage / 100;
    }
}