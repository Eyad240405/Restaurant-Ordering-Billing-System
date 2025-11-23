package payment;

import order.Order;

public class CashPayment implements PaymentMethod {
    @Override public PaymentResult pay(Order order, double amount) {
        return PaymentResult.success("CASH-" + order.id());
    }
}