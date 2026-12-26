package Strategy;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService(new CreditCartPayment());
        paymentService.processPayment(100);

        paymentService.setPaymentStrategy(new PayPalPayment());
        paymentService.processPayment(200);
    }
}
