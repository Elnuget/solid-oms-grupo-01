public class OrderNotifier {
    private final EmailSender emailSender;

    public OrderNotifier(EmailSender emailSender) {
        if (emailSender == null) {
            throw new IllegalArgumentException("EmailSender must not be null");
        }
        this.emailSender = emailSender;
    }

    public void notifyOrderConfirmed(Order order) {
        emailSender.sendEmail("Order confirmed: " + order.getId());
    }
}
