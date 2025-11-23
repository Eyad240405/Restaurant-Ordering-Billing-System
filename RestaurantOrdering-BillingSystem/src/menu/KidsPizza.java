package menu;

public class KidsPizza extends EasternPizza {
    @Override public String getName() { return "Kids Eastern Pizza"; }
    @Override public double getPrice() { return super.getPrice() - 2.0; }
}
