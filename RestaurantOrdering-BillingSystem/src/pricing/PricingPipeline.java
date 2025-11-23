package pricing;

import menu.MenuItems;
import order.Order;

import java.util.List;

public class PricingPipeline {
    private final List<DiscountStrategy> discounts;
    private final double taxRate; // e.g., 0.14 for 14%

    public PricingPipeline(List<DiscountStrategy> discounts, double taxRate) {
        this.discounts = discounts;
        this.taxRate = taxRate;
    }

    public void apply(Order order) {
        double subtotal = order.items().stream().mapToDouble(MenuItems::getPrice).sum();
        double discountTotal = discounts.stream().mapToDouble(d -> d.apply(order)).sum();
        double taxable = Math.max(0.0, subtotal - discountTotal);
        double tax = taxable * taxRate;
        double total = taxable + tax;
        order.setPricing(subtotal, discountTotal, tax, total);
    }
}