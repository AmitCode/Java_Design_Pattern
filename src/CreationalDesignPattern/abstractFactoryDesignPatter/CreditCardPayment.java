package CreationalDesignPattern.abstractFactoryDesignPatter;

public class CreditCardPayment implements Payment{
    @Override
    public void createPayment() {
        System.out.println("Payment method is CreditCard!...");
    }
}
