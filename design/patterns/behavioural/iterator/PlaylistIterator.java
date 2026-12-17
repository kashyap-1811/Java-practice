package design.patterns.behavioural.iterator;

import java.util.Iterator;

public class PlaylistIterator implements Iterator<String> {
    private String[] songs;
    private int index;

    public PlaylistIterator(String[] songs) {
        this.songs = songs;
    }

    @Override
    public boolean hasNext() {
        return index < songs.length;
    }

    @Override
    public String next() {
        return songs[index++];
    }
}
