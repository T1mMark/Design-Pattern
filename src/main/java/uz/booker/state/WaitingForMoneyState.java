package uz.booker.state;

public class WaitingForMoneyState implements State{

    private VendingMachine vendingMachine;

    public WaitingForMoneyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Деньги внесены.");
        vendingMachine.setState(vendingMachine.getHasMoneyState());
    }

    @Override
    public void dispenseDrink() {
        System.out.println("Вы не внесли деньги.");
    }

    @Override
    public void ejectMoney() {
        System.out.println("Вы не внесли деньги.");
    }
}
