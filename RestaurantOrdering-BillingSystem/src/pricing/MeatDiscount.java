package pricing;

import order.Order;

public class MeatDiscount implements DiscountStrategy {
    @Override public double apply(Order order) {
        return order.items().stream()
                .filter(i -> i.getName().toLowerCase().contains("meat") || i.getName().toLowerCase().contains("beef"))
                .count() * 1.00;
    }
}