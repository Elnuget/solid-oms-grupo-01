public abstract class Payment {
    /**
     * Processes a payment for a positive order amount.
     * Precondition: amountCents > 0.
     * Postcondition: returns the amount collected immediately in cents,
     * guaranteed within [0, amountCents] according to the payment modality.
     */
    public final long pay(long amountCents) {
        if (amountCents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        long collected = collectNow(amountCents);
        if (collected < 0 || collected > amountCents) {
            throw new IllegalStateException("Collected amount out of contract bounds");
        }
        return collected;
    }

    protected abstract long collectNow(long amountCents);
}
