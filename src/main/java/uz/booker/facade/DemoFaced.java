package uz.booker.facade;

public class DemoFaced {
    public static void main(String[] args) {
        Projector projector = new Projector();
        DVDPlayer dvdPlayer = new DVDPlayer();
        SoundSystem soundSystem = new SoundSystem();
        Lights lights = new Lights();

        // Создание фасада для управления кинотеатром
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(projector, dvdPlayer, soundSystem, lights);

        // Использование фасада для начала и завершения сеанса
        homeTheater.watchMovie("Интерстеллар");
        System.out.println(); // Разделитель
        homeTheater.endMovie();
    }

}
