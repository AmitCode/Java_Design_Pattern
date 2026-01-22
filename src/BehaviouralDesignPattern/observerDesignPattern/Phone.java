package BehaviouralDesignPattern.observerDesignPattern;

public class Phone implements Observer {
    long currentStockPrices = 10;
    @Override
    public void update(long stockPrices) {
        this.currentStockPrices = stockPrices;
        display();
    }
    public void display() {
        System.out.println("Current Stock Prices on Phone: " + currentStockPrices);
    }
}
