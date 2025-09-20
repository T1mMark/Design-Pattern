package uz.booker.state;

public class HasMoneyState implements State{
    private VendingMachine vendingMachine;

    public HasMoneyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Деньги уже внесены.");
    }

    @Override
    public void dispenseDrink() {
        System.out.println("Выдача напитка.");
        vendingMachine.setState(vendingMachine.getNoDrinkState());
    }

    @Override
    public void ejectMoney() {
        System.out.println("Возврат денег.");
        vendingMachine.setState(vendingMachine.getWaitingForMoneyState());
    }
}
