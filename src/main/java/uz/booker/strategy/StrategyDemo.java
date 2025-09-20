package uz.booker.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        // Используем стратегию сложения
        Context context = new Context(new OperationAdd());
        System.out.println("10 + 5 = " + context.executeStrategy(10, 5));

        // Используем стратегию вычитания
        context = new Context(new OperationSubtract());
        System.out.println("10 - 5 = " + context.executeStrategy(10, 5));

        // Используем стратегию умножения
        context = new Context(new OperationMultiply());
        System.out.println("10 * 5 = " + context.executeStrategy(10, 5));
    }
}
