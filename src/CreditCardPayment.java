public class CreditCardPayment extends Payment {
    @Override
    protected long collectNow(long amountCents) {
        return amountCents;
    }
}
