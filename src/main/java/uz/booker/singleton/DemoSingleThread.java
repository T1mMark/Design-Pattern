package uz.booker.singleton;

public class DemoSingleThread {

    public static void main(String[] args) {

        SingletonEx singleton1 = SingletonEx.getInstance();
        singleton1.showMessage();

        SingletonEx singleton2 = SingletonEx.getInstance();
        singleton2.showMessage();

        // Проверка, что оба объекта ссылаются на один и тот же экземпляр
        if (singleton1 == singleton2) {
            System.out.println("Оба объекта ссылаются на один и тот же экземпляр Singleton");
        }
        System.out.println("----------------------");
        System.out.println("If you see the same value, then singleton was reused (yay!)" + "\n" +
                "If you see different values, then 2 singletons were created (booo!!)" + "\n\n" +
                "RESULT:" + "\n");
        Singleton singleton = Singleton.getInstance("FOO");
        Singleton anotherSingleton = Singleton.getInstance("BAR");
        System.out.println(singleton.value);
        System.out.println(anotherSingleton.value);
    }
}
