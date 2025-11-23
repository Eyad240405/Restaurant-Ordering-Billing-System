package factory;

import menu.*;

public class NonVegetarianFactory implements MenuFactory {
    @Override public Pizza createPizza(String variant) {
        return switch (variant.toLowerCase()) {
            case "eastern" -> new NonVegetarianPizza(); // eastern style non-veg
            default -> new NonVegetarianPizza();
        };
    }
    @Override
    public Burger createBurger(String variant) {
        return switch (variant.toLowerCase()) {
            case "chicken" -> new ChickenBurger();
            case "meat" -> new MeatBurger();
            default -> new NonVegetarianBurger();
        };
    }
}
