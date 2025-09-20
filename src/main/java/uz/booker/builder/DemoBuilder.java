package uz.booker.builder;

public class DemoBuilder {
    public static void main(String[] args) {
        Car car = new Car.CarBuilder()
                .setMake("Toyota")
                .setEngine("V6")
                .setDoors(4)
                .setColor("Черный")
                .build();

        car.showDetails();

        House house = new House.HouseBuilder()
                .buildFoundation("Бетонный фундамент")
                .buildStructure("Деревянная конструкция")
                .buildRoof("Черепичная крыша")
                .buildRooms(5)
                .build();

        // Вывод информации о доме
        house.showHouseDetails();
    }

}
