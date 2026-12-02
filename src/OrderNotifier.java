public class OrderNotifier {
    private final NotificationService notifications = new EmailNotification();

    public void notifyOrderConfirmed(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
