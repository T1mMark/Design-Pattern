package uz.booker.iterator;

public class DJ {
    private RockSongCollection rockSongs;
    private PopSongCollection popSongs;

    public DJ(RockSongCollection rockSongs, PopSongCollection popSongs) {
        this.rockSongs = rockSongs;
        this.popSongs = popSongs;
    }

    public void printSongs() {
        SongIterator rockIterator = rockSongs.createIterator();
        SongIterator popIterator = popSongs.createIterator();

        System.out.println("Рок песни:");
        printSongs(rockIterator);

        System.out.println("\nПоп песни:");
        printSongs(popIterator);
    }

    private void printSongs(SongIterator iterator) {
        while (iterator.hasNext()) {
            Song song = iterator.next();
            System.out.println(song);
        }
    }
}
