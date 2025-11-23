package menu;

public class VegetarianPizza extends ItalianPizza {
    @Override public String getName() { return "Vegetarian Italian Pizza"; }
    @Override public double getPrice() { return super.getPrice(); }
}