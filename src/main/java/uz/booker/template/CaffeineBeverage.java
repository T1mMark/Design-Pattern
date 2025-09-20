package uz.booker.template;

public abstract class CaffeineBeverage {
    // Шаблонный метод, который не может быть изменен
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Общий шаг: вскипятить воду
    private void boilWater() {
        System.out.println("Вскипятить воду");
    }

    // Абстрактный метод, который будет реализован в подклассах
    protected abstract void brew();

    // Общий шаг: налить в чашку
    private void pourInCup() {
        System.out.println("Налить в чашку");
    }

    // Абстрактный метод для добавления приправ
    protected abstract void addCondiments();
}
