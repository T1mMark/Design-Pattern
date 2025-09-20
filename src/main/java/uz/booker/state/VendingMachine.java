package uz.booker.state;

public class VendingMachine {
    private State waitingForMoneyState;
    private State hasMoneyState;
    private State noDrinkState;

    private State currentState;

    public VendingMachine() {
        waitingForMoneyState = new WaitingForMoneyState(this);
        hasMoneyState = new HasMoneyState(this);
        noDrinkState = new NoDrinkState(this);

        currentState = waitingForMoneyState; // Автомат начинается с ожидания денег
    }

    // Методы для выполнения операций
    public void insertMoney() {
        currentState.insertMoney();
    }

    public void dispenseDrink() {
        currentState.dispenseDrink();
    }

    public void ejectMoney() {
        currentState.ejectMoney();
    }

    // Установка текущего состояния
    public void setState(State state) {
        this.currentState = state;
    }

    // Геттеры для состояний
    public State getWaitingForMoneyState() {
        return waitingForMoneyState;
    }

    public State getHasMoneyState() {
        return hasMoneyState;
    }

    public State getNoDrinkState() {
        return noDrinkState;
    }
}
