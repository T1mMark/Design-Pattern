package uz.booker.iterator;

import java.util.List;

public class RockSongIterator implements SongIterator {
    private List<Song> songs;
    private int position = 0;

    public RockSongIterator(List<Song> songs) {
        this.songs = songs;
    }

    // Метод проверки, есть ли следующий элемент
    @Override
    public boolean hasNext() {
        return position < songs.size();
    }

    // Метод возвращающий следующий элемент
    @Override
    public Song next() {
        Song song = songs.get(position);
        position++;
        return song;
    }
}
