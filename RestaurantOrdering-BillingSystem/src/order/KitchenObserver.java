package order;

public class KitchenObserver implements OrderObserver {
    @Override public void onOrderPlaced(Order order) {
        System.out.println("[Kitchen] Prepare order: " + order.id());
    }
}