package CreationalDesignPattern.abstractFactoryDesignPatter;

public abstract class PaymentFactoryClass {
    abstract public Payment createPaymentMethod();
    abstract public PaymentNotification getPaymentNotification();
}
