package menu;

public class Sauce extends AddOnDecorator {
    public Sauce(MenuItems item) { super(item); }
    @Override public String getName() { return item.getName() + " + Sauce"; }
    @Override public double getPrice() { return item.getPrice() + 0.75; }
}
