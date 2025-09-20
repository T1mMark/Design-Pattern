package uz.booker.decorator;

public class DemoDecorator {
    public static void main(String[] args) {
        // Простой кофе
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " | Стоимость: " + coffee.getCost());

        // Кофе с молоком
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " | Стоимость: " + coffee.getCost());

        // Кофе с молоком и сахаром
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " | Стоимость: " + coffee.getCost());
    }
}
