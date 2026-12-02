public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoices;
    private final OrderNotifier notifier;

    public OrderService(
            OrderRepository repository,
            DiscountCalculator discounts,
            InvoiceGenerator invoices,
            OrderNotifier notifier) {
        if (repository == null || discounts == null || invoices == null || notifier == null) {
            throw new IllegalArgumentException("Dependencies must not be null");
        }
        this.repository = repository;
        this.discounts = discounts;
        this.invoices = invoices;
        this.notifier = notifier;
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        notifier.notifyOrderConfirmed(order);
        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}
