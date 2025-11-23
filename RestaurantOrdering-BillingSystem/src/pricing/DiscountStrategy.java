package pricing;

import order.Order;

public interface DiscountStrategy {
    double apply(Order order);
}