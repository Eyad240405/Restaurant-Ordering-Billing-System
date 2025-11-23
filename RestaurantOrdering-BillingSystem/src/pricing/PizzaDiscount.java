package pricing;

import order.Order;

public class PizzaDiscount implements DiscountStrategy {
    @Override public double apply(Order order) {
        return order.items().stream()
                .filter(i -> i.getName().toLowerCase().contains("pizza"))
                .count() * 0.50;
    }
}