package uz.booker.decorator;

public class SugarDecorator extends CoffeeDecorator{
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", с сахаром";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 10; // Добавляем стоимость сахара
    }
}
