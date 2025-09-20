package uz.booker.iterator;

public class DemoIterator {
    public static void main(String[] args) {
        RockSongCollection rockSongs = new RockSongCollection();
        PopSongCollection popSongs = new PopSongCollection();

        DJ dj = new DJ(rockSongs, popSongs);
        dj.printSongs();
    }
}
