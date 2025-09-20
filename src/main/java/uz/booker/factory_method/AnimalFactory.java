package uz.booker.factory_method;

public abstract class AnimalFactory {
    public abstract Animal createAnimal();

    public void makeSound() {
        Animal animal = createAnimal();
        animal.sound();
    }
}
