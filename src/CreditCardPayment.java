public class CreditCardPayment extends Payment {
    // Immediate payment: collects the full amount now.
    @Override
    public long pay(long amountCents) { return amountCents; }
}