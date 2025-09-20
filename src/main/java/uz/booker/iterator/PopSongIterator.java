package uz.booker.iterator;

public class PopSongIterator implements SongIterator{
    private Song[] songs;
    private int position = 0;

    public PopSongIterator(Song[] songs) {
        this.songs = songs;
    }

    @Override
    public boolean hasNext() {
        return position < songs.length && songs[position] != null;
    }

    @Override
    public Song next() {
        Song song = songs[position];
        position++;
        return song;
    }
}
