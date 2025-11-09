package CreationalDesignPattern.abstractFactoryDesignPatter;

public class PaytmPaymentNotification implements PaymentNotification {
    @Override
    public void paymentNotification() {
        System.out.println("Payment using Paytm is done!...");
    }
}
