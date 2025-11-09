package CreationalDesignPattern.abstractFactoryDesignPatter;

public class PaytmFactoryClass extends PaymentFactoryClass{
    @Override
    public PaytmPaymentMethod createPaymentMethod() {
        return new PaytmPaymentMethod();
    }
    @Override
    public PaymentNotification getPaymentNotification() {
        return new PaytmPaymentNotification();
    }
}
