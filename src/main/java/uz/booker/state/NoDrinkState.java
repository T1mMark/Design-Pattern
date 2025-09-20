package uz.booker.state;

public class NoDrinkState implements State{
    private VendingMachine vendingMachine;

    public NoDrinkState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Автомат пуст. Деньги не принимаются.");
    }

    @Override
    public void dispenseDrink() {
        System.out.println("Напитки закончились.");
    }

    @Override
    public void ejectMoney() {
        System.out.println("Нет денег для возврата.");
    }
}
