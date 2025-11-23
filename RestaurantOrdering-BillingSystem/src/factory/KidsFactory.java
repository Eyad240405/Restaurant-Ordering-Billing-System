package factory;

import menu.*;

public class KidsFactory implements MenuFactory {
    @Override public Pizza createPizza(String variant) { return new KidsPizza(); }
    @Override public Burger createBurger(String variant) { return new KidsBurger(); }
}