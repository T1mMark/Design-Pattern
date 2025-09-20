package uz.booker.facade;

public class SoundSystem {
    public void on() {
        System.out.println("Звуковая система включена");
    }

    public void setVolume(int level) {
        System.out.println("Громкость установлена на: " + level);
    }

    public void off() {
        System.out.println("Звуковая система выключена");
    }
}
