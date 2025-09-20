package uz.booker.factory_method;

public class DemoFactoryMethodAnimal {
    public static void main(String[] args) {
        // Фабрика для создания собак
        AnimalFactory dogFactory = new DogFactory();
        dogFactory.makeSound();

        // Фабрика для создания кошек
        AnimalFactory catFactory = new CatFactory();
        catFactory.makeSound();
    }
}
