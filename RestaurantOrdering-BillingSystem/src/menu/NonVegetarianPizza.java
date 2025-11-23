package menu;

public class NonVegetarianPizza extends ItalianPizza {
    @Override public String getName() { return "Non-Vegetarian Italian Pizza"; }
    @Override public double getPrice() { return super.getPrice() + 2.0; }
}