package CreationalDesignPattern.abstractFactoryDesignPatter;

public class CreditCardPaymentFactory extends PaymentFactoryClass {

    @Override
    public CreditCardPayment createPaymentMethod() {
        return new CreditCardPayment();
    }

    @Override
    public PaymentNotification getPaymentNotification() {
        return new CreditCardPaymentNotification();
    }

}
