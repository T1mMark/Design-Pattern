package uz.booker.decorator;

public class SimpleCoffee implements Coffee{
    @Override
    public String getDescription() {
        return "Простой кофе";
    }

    @Override
    public double getCost() {
        return 50;
    }
}
