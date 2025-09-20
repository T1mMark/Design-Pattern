package uz.booker.template;

public class Tea extends CaffeineBeverage{
    @Override
    protected void brew() {
        System.out.println("Заварить чайный пакетик");

    }

    @Override
    protected void addCondiments() {
        System.out.println("Добавить лимон");

    }
}
