public abstract class Payment {
    /*
     * Contract of pay(amountCents):
     * - Precondition: amountCents is greater than 0.
     * - Postcondition: returns the amount collected immediately,
     *   always between 0 and amountCents (never negative, never more).
     * - Each payment type defines how much is collected now:
     *   immediate payments collect the full amount,
     *   deferred payments collect 0 now and the rest later.
     * - Callers must not check the concrete payment type.
     */
    public abstract long pay(long amountCents);
}