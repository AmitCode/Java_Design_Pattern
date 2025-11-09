package CreationalDesignPattern.abstractFactoryDesignPatter;

public class PaytmPaymentMethod implements Payment{
    @Override
    public void createPayment() {
        System.out.println("Payment method is Paytm!...");
    }
}
