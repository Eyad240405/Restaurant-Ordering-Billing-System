package menu;

public class Topping extends AddOnDecorator {
    public Topping(MenuItems item) { super(item); }
    @Override public String getName() { return item.getName() + " + Topping"; }
    @Override public double getPrice() { return item.getPrice() + 1.0; }
}