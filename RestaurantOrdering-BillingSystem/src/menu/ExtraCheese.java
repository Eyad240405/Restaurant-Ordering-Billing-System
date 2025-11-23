package menu;

public class ExtraCheese extends AddOnDecorator {
    public ExtraCheese(MenuItems item) { super(item); }
    @Override public String getName() { return item.getName() + " + Extra Cheese"; }
    @Override public double getPrice() { return item.getPrice() + 1.5; }
}