package menu;

public class NonVegetarianBurger implements Burger {
    @Override public String getName() { return "Non-Vegetarian Burger"; }
    @Override public double getPrice() { return 7.0; }
}
