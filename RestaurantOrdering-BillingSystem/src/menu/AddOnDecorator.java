package menu;

public abstract class AddOnDecorator implements MenuItems {
    protected final MenuItems item;
    protected AddOnDecorator(MenuItems item) { this.item = item; }
    @Override public String getName() { return item.getName(); }
    @Override public double getPrice() { return item.getPrice(); }
}