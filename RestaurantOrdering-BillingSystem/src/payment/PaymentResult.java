package payment;

public record PaymentResult(boolean success, String transactionId, String message) {
    public static PaymentResult success(String id) { return new PaymentResult(true, id, "OK"); }
    public static PaymentResult failure(String msg) { return new PaymentResult(false, null, msg); }
}