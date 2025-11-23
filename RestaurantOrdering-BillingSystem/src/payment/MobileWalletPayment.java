package payment;

import order.Order;

public class MobileWalletPayment implements PaymentMethod {
    private final String walletId;
    public MobileWalletPayment(String walletId) { this.walletId = walletId; }
    @Override public PaymentResult pay(Order order, double amount) {
        if (walletId == null || walletId.isBlank()) return PaymentResult.failure("Invalid wallet");
        return PaymentResult.success("WALLET-" + walletId);
    }
}