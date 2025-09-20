package uz.booker.builder;

public class Car {
    private String make;
    private String engine;
    private int doors;
    private String color;

    private Car(CarBuilder builder) {
        this.make = builder.make;
        this.engine = builder.engine;
        this.doors = builder.doors;
        this.color = builder.color;
    }

    public void showDetails() {
        System.out.println("Марка: " + make);
        System.out.println("Двигатель: " + engine);
        System.out.println("Количество дверей: " + doors);
        System.out.println("Цвет: " + color);
    }

    public static class CarBuilder{
        private String make;
        private String engine;
        private int doors;
        private String color;

        public CarBuilder setMake(String make) {
            this.make = make;
            return this;
        }

        public CarBuilder setEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public CarBuilder setColor(String color) {
            this.color = color;
            return this;
        }

        public Car build(){
            return new Car(this);
        }
    }

}
