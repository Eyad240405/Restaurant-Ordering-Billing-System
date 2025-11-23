package payment;

import order.Order;

public interface PaymentMethod {
    PaymentResult pay(Order order, double amount);
}