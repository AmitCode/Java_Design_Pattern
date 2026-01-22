package BehaviouralDesignPattern.observerDesignPattern;

public class Laptop implements Observer {
    long currentStockPrices = 10;
    @Override
    public void update(long stockPrices) {
        this.currentStockPrices = stockPrices;
        display();
    }
    public void display() {
        System.out.println("Current Stock Prices on Laptop: " + currentStockPrices);
    }
}
