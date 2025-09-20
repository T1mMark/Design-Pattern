package uz.booker.facade;

public class DVDPlayer {
    public void on() {
        System.out.println("DVD-плеер включен");
    }

    public void play(String movie) {
        System.out.println("Воспроизведение фильма: " + movie);
    }

    public void off() {
        System.out.println("DVD-плеер выключен");
    }
}
