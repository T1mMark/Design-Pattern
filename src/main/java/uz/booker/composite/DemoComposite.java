package uz.booker.composite;

public class DemoComposite {
    public static void main(String[] args) {
        // Создание отдельных блюд
        MenuItem pasta = new MenuItem("Паста", 12.50);
        MenuItem pizza = new MenuItem("Пицца", 8.75);
        MenuItem salad = new MenuItem("Салат", 6.00);
        MenuItem burger = new MenuItem("Бургер", 9.50);

        // Создание меню для основных блюд
        Menu mainCourseMenu = new Menu("Основные блюда");
        mainCourseMenu.addComponent(pasta);
        mainCourseMenu.addComponent(pizza);

        // Создание меню для закусок
        Menu appetizersMenu = new Menu("Закуски");
        appetizersMenu.addComponent(salad);
        appetizersMenu.addComponent(burger);

        // Создание главного меню, которое включает подменю для основных блюд и закусок
        Menu allMenu = new Menu("Главное меню");
        allMenu.addComponent(mainCourseMenu);
        allMenu.addComponent(appetizersMenu);

        // Показать всё меню ресторана
        allMenu.display();
    }
}
