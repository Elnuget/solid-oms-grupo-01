public class OrderNotifier {
    private final EmailSender emailSender = new EmailNotification();

    public void notifyOrderConfirmed(Order order) {
        emailSender.sendEmail("Order confirmed: " + order.getId());
    }
}
