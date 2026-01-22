package BehaviouralDesignPattern.observerDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class StockPriceObserver implements ObserverOperations {
    List<Observer> observers = new ArrayList<Observer>();
    long stockPrice=25;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    @Override
    public void updateDateObserver(long stockPrices) {
        this.stockPrice=stockPrices;
        notifyObservers();
    }

    @Override
    public void notifyObservers() {
        for(Observer observer : observers) {
            observer.update(stockPrice);
        }
    }

}
