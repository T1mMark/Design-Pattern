package uz.booker.adapter;

public class Mp4Player implements AdvancedMediaPlayer{
    @Override
    public void playVlc(String fileName) {
        // Ничего не делаем
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("Воспроизведение MP4 файла: " + fileName);
    }
}
