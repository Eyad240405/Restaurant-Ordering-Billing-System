package payment;

import order.Order;

public class CreditCardPayment implements PaymentMethod {
    private final String cardToken;
    public CreditCardPayment(String cardToken) { this.cardToken = cardToken; }
    @Override public PaymentResult pay(Order order, double amount) {
        if (cardToken == null || cardToken.isBlank()) return PaymentResult.failure("Invalid card token");
        return PaymentResult.success("CARD-" + cardToken);
    }
}
