package uz.booker.abstract_factory;

public class DemoAbstractFactory {
    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        Application app = new Application(factory);
        app.paint();  // Вывод: Рисуем кнопку для Windows, Рисуем флажок для Windows

        // Пример для macOS
        factory = new MacOSFactory();
        app = new Application(factory);
        app.paint();
    }
}
