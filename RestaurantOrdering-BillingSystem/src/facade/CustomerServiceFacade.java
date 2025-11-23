package facade;

import factory.*;
import menu.*;
import order.*;
import payment.*;
import pricing.*;

import java.util.List;
import java.util.Scanner;

public class CustomerServiceFacade implements CustomerService {
    private final OrderSubject subject;
    private final PricingPipeline pipeline;
    private final Scanner scanner = new Scanner(System.in);

    private Order order;
    private MenuFactory factory;

    public CustomerServiceFacade(OrderSubject subject, PricingPipeline pipeline) {
        this.subject = subject;
        this.pipeline = pipeline;
    }

    @Override
    public void createOrder() {
        System.out.println("Choose Menu Type:");
        System.out.println("1. Vegetarian");
        System.out.println("2. Non-Vegetarian");
        System.out.println("3. Kids");
        int menuChoice = readInt();

        factory = switch (menuChoice) {
            case 1 -> new VegetarianFactory();
            case 2 -> new NonVegetarianFactory();
            case 3 -> new KidsFactory();
            default -> { System.out.println("Invalid menu type, defaulting to Vegetarian"); yield new VegetarianFactory(); }
        };

        order = new Order(subject);

        System.out.println("Choose Order Type:");
        System.out.println("1. Dine-In");
        System.out.println("2. Delivery");
        System.out.println("3. Takeaway");
        int typeChoice = readInt();
        order.setType(switch (typeChoice) {
            case 1 -> OrderType.DINE_IN;
            case 2 -> OrderType.DELIVERY;
            case 3 -> OrderType.TAKEAWAY;
            default -> OrderType.DINE_IN;
        });

        boolean ordering = true;
        while (ordering) {
            System.out.println("\nChoose Item Type:");
            System.out.println("1. Pizza");
            System.out.println("2. Burger");
            System.out.println("3. Finish Order");
            int itemChoice = readInt();

            if (itemChoice == 3) { ordering = false; break; }

            MenuItems item = null;
            if (itemChoice == 1) {
                System.out.println("Pizza variant (Italian/Eastern):");
                String variant = scanner.next();
                item = factory.createPizza(variant);
            } else if (itemChoice == 2) {
                System.out.println("Burger variant (Classic/Chicken/Meat):");
                String variant = scanner.next();
                item = factory.createBurger(variant);
            } else {
                System.out.println("Invalid choice."); continue;
            }

            System.out.printf("Selected: %s ($%.2f)%n", item.getName(), item.getPrice());
            boolean addOnsLoop = true;
            while (addOnsLoop) {
                System.out.println("Add-ons:");
                System.out.println("1. Extra Cheese (+$1.50)");
                System.out.println("2. Sauce (+$0.75)");
                System.out.println("3. Topping (+$1.00)");
                System.out.println("4. No more add-ons");
                int addonChoice = readInt();
                switch (addonChoice) {
                    case 1 -> item = new ExtraCheese(item);
                    case 2 -> item = new Sauce(item);
                    case 3 -> item = new Topping(item);
                    case 4 -> addOnsLoop = false;
                    default -> System.out.println("Invalid add-on");
                }
            }

            order.addItem(item);
            System.out.printf("Item added: %s ($%.2f)%n", item.getName(), item.getPrice());
        }
    }

    @Override
    public void checkout() {
        order.confirm();                 // Observer notifications
        pipeline.apply(order);           // Pricing pipeline (subtotal, discounts, taxes, total)

        System.out.println("\nChoose Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. Credit Card");
        System.out.println("3. Mobile Wallet");
        int paymentChoice = readInt();

        PaymentMethod pm = switch (paymentChoice) {
            case 1 -> new CashPayment();
            case 2 -> {
                System.out.print("Enter card token: ");
                yield new CreditCardPayment(scanner.next());
            }
            case 3 -> {
                System.out.print("Enter wallet ID: ");
                yield new MobileWalletPayment(scanner.next());
            }
            default -> new CashPayment();
        };

        PaymentResult result = pm.pay(order, order.getTotal());
        System.out.println(result.success() ? "Payment successful: " + result.transactionId()
                : "Payment failed: " + result.message());
        billing();
    }

    @Override
    public void billing() {
        System.out.println("\nFinal Receipt:");
        order.printReceipt();
    }

    private int readInt() {
        while (!scanner.hasNextInt()) { System.out.println("Enter a number:"); scanner.next(); }
        return scanner.nextInt();
    }
}