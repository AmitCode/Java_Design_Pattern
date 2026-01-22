package BehaviouralDesignPattern.observerDesignPattern;

public interface ObserverOperations {
    public void addObserver(Observer observer);
    public void removeObserver(Observer observer);
    public void notifyObservers();
    public void updateDateObserver(long stockPrices);
}
