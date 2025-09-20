package uz.booker.template;

public class Coffee extends CaffeineBeverage{
    @Override
    protected void brew() {
        System.out.println("Заварить кофе");

    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавить сахар и молоко");

    }
}
