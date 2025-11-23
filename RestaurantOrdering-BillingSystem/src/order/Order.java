package order;

import menu.MenuItems;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String id = UUID.randomUUID().toString();
    private final List<MenuItems> items = new ArrayList<>();
    private final OrderSubject subject;
    private OrderType type = OrderType.DINE_IN;

    // pricing fields
    private double subtotal = 0.0;
    private double discounts = 0.0;
    private double taxes = 0.0;
    private double total = 0.0;

    public Order(OrderSubject subject) { this.subject = subject; }

    public String id() { return id; }
    public List<MenuItems> items() { return List.copyOf(items); }

    public void addItem(MenuItems item) {
        items.add(item);
        recomputeSubtotal();
    }

    public void setType(OrderType type) { this.type = type; }
    public OrderType getType() { return type; }

    public void confirm() {
        System.out.println("Order confirmed.");
        subject.notifyOrderPlaced(this);
    }

    public void setPricing(double subtotal, double discounts, double taxes, double total) {
        this.subtotal = subtotal;
        this.discounts = discounts;
        this.taxes = taxes;
        this.total = total;
    }

    public double getTotal() { return total; }

    private void recomputeSubtotal() {
        this.subtotal = items.stream().mapToDouble(MenuItems::getPrice).sum();
    }

    public void printReceipt() {
        System.out.println("----- Receipt -----");
        System.out.println("Order ID: " + id);
        System.out.println("Order Type: " + type);
        for (MenuItems item : items) {
            System.out.printf("- %s: $%.2f%n", item.getName(), item.getPrice());
        }
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discounts: -$%.2f%n", discounts);
        System.out.printf("Tax: $%.2f%n", taxes);
        System.out.printf("Total: $%.2f%n", total);
        System.out.println("-------------------");
    }
}
