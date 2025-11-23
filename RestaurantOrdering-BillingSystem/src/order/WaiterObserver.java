package order;

public class WaiterObserver implements OrderObserver {
    @Override public void onOrderPlaced(Order order) {
        System.out.println("[Waiter] Notify table/counter for order: " + order.id());
    }
}