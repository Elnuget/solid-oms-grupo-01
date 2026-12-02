public class Main {
    public static void main(String[] args) {
        DiscountCalculator discounts = new DiscountCalculator();
        InvoiceGenerator invoices = new InvoiceGenerator();
        OrderNotifier notifier = new OrderNotifier(new EmailNotification());

        OrderService primaryService = new OrderService(
                new MemoryOrderRepository(), discounts, invoices, notifier);
        primaryService.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment());
        primaryService.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment());
        primaryService.processOrder(new Order("A03", 10000, "VIP"), new CreditCardPayment());

        OrderService alternativeService = new OrderService(
                new ListOrderRepository(), discounts, invoices, notifier);
        alternativeService.processOrder(new Order("A04", 15000, "VIP"), new DeferredPayment());
        Order loaded = alternativeService.findOrder("A04");
        System.out.println("ALT_REPO_FIND A04=" + (loaded != null ? loaded.getId() : "null")
                + " | missing=" + alternativeService.findOrder("missing"));
    }
}
