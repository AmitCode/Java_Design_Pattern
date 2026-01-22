package BehaviouralDesignPattern.observerDesignPattern;

/*Observer design pattern is behavioural design pattern which implements on one-to-many relationship
between object.
---> If main object changes other related objects will be notified.*/
public class ObserverDesignPattern {
    public static void main(String[] args) {
        Observer phone = new Phone();
        Observer laptop = new Laptop();
        StockPriceObserver stockPriceObserver = new StockPriceObserver();
        stockPriceObserver.addObserver(phone);
        stockPriceObserver.addObserver(laptop);
        stockPriceObserver.updateDateObserver(250);
    }
}
