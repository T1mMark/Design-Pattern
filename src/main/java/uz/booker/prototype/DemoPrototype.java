package uz.booker.prototype;

public class DemoPrototype {
    public static void main(String[] args) {
        ShapeCache.loadCache();  // Загрузка кеша с объектами

        // Получение клонированного объекта Circle
        Shape clonedShape1 = ShapeCache.getShape("1");
        System.out.println("Фигура: " + clonedShape1.getType());
        clonedShape1.draw();

        // Получение клонированного объекта Square
        Shape clonedShape2 = ShapeCache.getShape("2");
        System.out.println("Фигура: " + clonedShape2.getType());
        clonedShape2.draw();
    }
}
