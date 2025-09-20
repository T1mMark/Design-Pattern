package uz.booker.strategy;

public class Context {
    private Strategy strategy;

    // Установка стратегии
    public Context(Strategy strategy) {
        this.strategy = strategy;
    }

    // Выполнение операции с использованием выбранной стратегии
    public int executeStrategy(int num1, int num2) {
        return strategy.doOperation(num1, num2);
    }
}
