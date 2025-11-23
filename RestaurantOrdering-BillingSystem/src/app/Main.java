package app;

import facade.CustomerService;
import facade.CustomerServiceFacade;
import order.KitchenObserver;
import order.OrderSubject;
import order.WaiterObserver;
import pricing.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Observer setup
        OrderSubject subject = new OrderSubject();
        subject.subscribe(new KitchenObserver());
        subject.subscribe(new WaiterObserver());

        // Discounts + tax
        List<DiscountStrategy> discounts = List.of(
                new PizzaDiscount(),
                new ChickenDiscount(),
                new MeatDiscount()
        );
        PricingPipeline pipeline = new PricingPipeline(discounts, 0.14);

        // Facade orchestration
        CustomerService service = new CustomerServiceFacade(subject, pipeline);
        service.createOrder();
        service.checkout();
    }
}