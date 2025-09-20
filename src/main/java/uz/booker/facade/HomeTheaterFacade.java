package uz.booker.facade;

public class HomeTheaterFacade {
    private Projector projector;
    private DVDPlayer dvdPlayer;
    private SoundSystem soundSystem;
    private Lights lights;

    public HomeTheaterFacade(Projector projector, DVDPlayer dvdPlayer, SoundSystem soundSystem, Lights lights) {
        this.projector = projector;
        this.dvdPlayer = dvdPlayer;
        this.soundSystem = soundSystem;
        this.lights = lights;
    }

    // Метод для начала просмотра фильма
    public void watchMovie(String movie) {
        System.out.println("Подготовка к просмотру фильма...");
        lights.dim(10);
        projector.on();
        soundSystem.on();
        soundSystem.setVolume(5);
        dvdPlayer.on();
        dvdPlayer.play(movie);
    }

    // Метод для завершения просмотра фильма
    public void endMovie() {
        System.out.println("Завершение просмотра фильма...");
        projector.off();
        dvdPlayer.off();
        soundSystem.off();
    }
}
