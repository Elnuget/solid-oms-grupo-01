public class OrderManagementTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static OrderService createService(OrderRepository repository) {
        return new OrderService(
                repository,
                new DiscountCalculator(),
                new InvoiceGenerator(),
                new OrderNotifier(new EmailNotification()));
    }

    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        Order regular = new Order("T1", 10000, "REGULAR");
        Order premium = new Order("T2", 20000, "PREMIUM");
        Order vip = new Order("T4", 10000, "VIP");

        check("Regular discount", calculator.finalAmount(regular) == 9500);
        check("Premium discount", calculator.finalAmount(premium) == 18000);
        check("No discount", calculator.finalAmount(new Order("T3", 10000, "OTHER")) == 10000);
        check("VIP discount", calculator.finalAmount(vip) == 8000);

        OrderService service = createService(new MemoryOrderRepository());
        check("Immediate payment", service.processOrder(regular, new CreditCardPayment()) == 9500);
        check("Deferred payment", service.processOrder(premium, new DeferredPayment()) == 0);
        check("VIP order payment", service.processOrder(vip, new CreditCardPayment()) == 8000);

        Payment immediate = new CreditCardPayment();
        Payment deferred = new DeferredPayment();
        check("LSP immediate payment contract", immediate.pay(10000) == 10000);
        check("LSP deferred payment contract", deferred.pay(10000) == 0);
        check("LSP order immediate", service.processOrder(new Order("T5", 10000, "OTHER"), immediate) == 10000);
        check("LSP order deferred", service.processOrder(new Order("T6", 10000, "OTHER"), deferred) == 0);

        check("Stored regular order", service.findOrder("T1") == regular);
        check("Stored deferred order", service.findOrder("T2") == premium);
        check("Unknown order", service.findOrder("missing") == null);

        OrderService altService = createService(new ListOrderRepository());
        Order altOrder = new Order("T7", 10000, "VIP");
        check("DIP alternative repo process", altService.processOrder(altOrder, new CreditCardPayment()) == 8000);
        check("DIP alternative repo find", altService.findOrder("T7") == altOrder);
        check("DIP alternative repo missing", altService.findOrder("missing") == null);

        System.out.println("Passed: " + passed);
    }
}
