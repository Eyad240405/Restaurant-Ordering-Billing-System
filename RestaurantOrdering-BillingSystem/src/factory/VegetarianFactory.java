package factory;

import menu.*;

public class VegetarianFactory implements MenuFactory {
    @Override public Pizza createPizza(String variant) {
        return switch (variant.toLowerCase()) {
            case "eastern" -> new EasternPizza();
            default -> new VegetarianPizza();
        };
    }
    @Override public Burger createBurger(String variant) { return new VegetarianBurger(); }
}