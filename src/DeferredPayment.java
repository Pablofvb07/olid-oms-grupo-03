public class DeferredPayment extends Payment {
    // Deferred payment: collects nothing now; the order is paid later.
    @Override
    public long pay(long amountCents) { return 0; }
}