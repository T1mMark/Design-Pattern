package uz.booker.visitor;

public class DemoVisitor {
    public static void main(String[] args) {
        // Создание элементов
        Element text1 = new Text("Привет, мир!");
        Element text2 = new Text("Это пример паттерна Visitor.");
        Element image1 = new Image("image1.jpg", 150);
        Element image2 = new Image("image2.png", 200);

        // Создание посетителя
        DocumentVisitor visitor = new DocumentVisitor();

        // Применение посетителя к элементам
        text1.accept(visitor);
        text2.accept(visitor);
        image1.accept(visitor);
        image2.accept(visitor);

        // Вывод результатов
        visitor.printResults();
    }
}
