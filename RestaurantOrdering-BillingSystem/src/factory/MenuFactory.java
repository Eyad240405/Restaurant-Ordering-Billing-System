package factory;

import menu.Burger;
import menu.Pizza;

public interface MenuFactory {
    Pizza createPizza(String variant);   // "Italian", "Eastern"
    Burger createBurger(String variant); // "Classic", "Double" (mapped within)
}