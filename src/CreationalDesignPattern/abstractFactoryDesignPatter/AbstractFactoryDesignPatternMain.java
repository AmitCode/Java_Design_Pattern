package CreationalDesignPattern.abstractFactoryDesignPatter;

public class AbstractFactoryDesignPatternMain {
    //This design pattern is build on the top of factory design patten but the only difference
    // is in this design pattern we basically have Factory Class That has of each concrete class.
    //It basically provides an interface to create the related or dependent families of
    // object without specifying the Concreate class.


    /*Note:::-
    Static Factory Pattern:-
    * If I have just one factory class with static methods that decide which concrete class object to create,
        then it is called a Static Factory Pattern (or Simple Factory).

    Factory Method Pattern:-
        If I have a factory interface or abstract class,
        and there are multiple concrete factory classes,
        each of which creates its own concrete product,
        then it is a Factory Method Pattern.

    Abstract Factory Pattern:-
        If I have two or more related interfaces (for example, Payment and Notification),
        and each has multiple concrete implementations,
        and I have a separate factory class for each family (for example, PaytmFactory, CreditCardFactory),
        and there is a common abstract factory interface or parent factory class that defines all creation methods,
        then it is an Abstract Factory Pattern.*/
    public static void main(String[] args) {
        PaymentFactoryClass factoryClass = new PaytmFactoryClass();
        Payment payment = factoryClass.createPaymentMethod();
        payment.createPayment();

        PaymentFactoryClass creditCardPayment = new CreditCardPaymentFactory();
        Payment creditCardPaymentMethod = creditCardPayment.createPaymentMethod();
        creditCardPaymentMethod.createPayment();

        //until not this is factory method design patter.
        //Now i am introducing new interface that is Payment Notification.

        PaymentNotification paymentNotification = factoryClass.getPaymentNotification();
        paymentNotification.paymentNotification();

        PaymentNotification creditCardPaymentNotification = creditCardPayment.getPaymentNotification();
        creditCardPaymentNotification.paymentNotification();


    }
}
