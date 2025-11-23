package order;

import java.util.ArrayList;
import java.util.List;

public class OrderSubject {
    private final List<OrderObserver> observers = new ArrayList<>();
    public void subscribe(OrderObserver observer) { observers.add(observer); }
    public void notifyOrderPlaced(Order order) {
        for (OrderObserver obs : observers) obs.onOrderPlaced(order);
    }
}
