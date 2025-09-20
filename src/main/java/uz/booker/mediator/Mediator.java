package uz.booker.mediator;

public interface Mediator {
    void notify(Component sender, String event);
}
