import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void newOrder(String foodName) {
        System.out.println("\n New order created: " + foodName);
        notifyAllObservers("New order: " + foodName);
    }

    private void notifyAllObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }
}
