package uz.booker.state;

public class DemoState {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        // Внесение денег и выдача напитка
        vendingMachine.insertMoney();    // Деньги внесены
        vendingMachine.dispenseDrink();  // Напиток выдан

        // Попытка внести деньги, когда напитков нет
        vendingMachine.insertMoney();    // Автомат пуст. Деньги не принимаются.
    }
}
