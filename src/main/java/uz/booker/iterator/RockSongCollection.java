package uz.booker.iterator;

import java.util.ArrayList;
import java.util.List;

public class RockSongCollection {
    private List<Song> songs;

    public RockSongCollection() {
        songs = new ArrayList<>();
        addSong("Back in Black", "AC/DC");
        addSong("Bohemian Rhapsody", "Queen");
        addSong("Stairway to Heaven", "Led Zeppelin");
    }

    public void addSong(String title, String artist) {
        Song song = new Song(title, artist);
        songs.add(song);
    }

    // Метод для создания нашего собственного итератора
    public SongIterator createIterator() {
        return new RockSongIterator(songs);
    }
}
