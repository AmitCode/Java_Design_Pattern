package CreationalDesignPattern.abstractFactoryDesignPatter;

public class CreditCardPaymentNotification implements PaymentNotification {
    @Override
    public void paymentNotification() {
        System.out.println("Payment using CreditCardPayment method is done.");
    }
}
