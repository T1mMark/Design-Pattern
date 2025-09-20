package uz.booker.iterator;

public class PopSongCollection {
    private Song[] songs;
    private int index = 0;

    public PopSongCollection() {
        songs = new Song[5]; // Максимальное количество песен
        addSong("Billie Jean", "Michael Jackson");
        addSong("Like a Prayer", "Madonna");
        addSong("Shape of You", "Ed Sheeran");
    }

    public void addSong(String title, String artist) {
        if (index < songs.length) {
            songs[index] = new Song(title, artist);
            index++;
        } else {
            System.out.println("Коллекция заполнена, невозможно добавить больше песен.");
        }
    }

    // Метод для создания итератора
    public SongIterator createIterator() {
        return new PopSongIterator(songs);
    }
}
