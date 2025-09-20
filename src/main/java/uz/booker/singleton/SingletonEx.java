package uz.booker.singleton;

public class SingletonEx {

    private static SingletonEx instance;

    private SingletonEx() {
        System.out.println("Создан экземпляр Singleton");
    }

    public static SingletonEx getInstance() {
        if (instance == null) {
            instance = new SingletonEx();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Привет из Singleton!");
    }

}
