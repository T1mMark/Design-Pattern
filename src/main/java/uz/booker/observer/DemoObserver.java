package uz.booker.observer;

public class DemoObserver {
    public static void main(String[] args) {
        Subject subject = new Subject();

        Observer observer1 = new ConcreteObserver("Наблюдатель 1");
        Observer observer2 = new ConcreteObserver("Наблюдатель 2");

        // Добавляем наблюдателей
        subject.addObserver(observer1);
        subject.addObserver(observer2);

        // Изменение состояния субъекта и уведомление наблюдателей
        subject.setState("Новое состояние 1");

        // Удаляем одного наблюдателя
        subject.removeObserver(observer1);

        // Изменение состояния и уведомление оставшегося наблюдателя
        subject.setState("Новое состояние 2");
    }
}
