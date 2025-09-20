package uz.booker.template;

public class DemoTemplate {
    public static void main(String[] args) {
        CaffeineBeverage tea = new Tea();
        tea.prepareRecipe(); // Приготовление чая

        System.out.println(); // Пустая строка для разделения выводов

        CaffeineBeverage coffee = new Coffee();
        coffee.prepareRecipe(); // Приготовление кофе
    }
}
