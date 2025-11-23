package pricing;

import order.Order;

public class ChickenDiscount implements DiscountStrategy {
    @Override public double apply(Order order) {
        return order.items().stream()
                .filter(i -> i.getName().toLowerCase().contains("chicken"))
                .count() * 0.75;
    }
}
