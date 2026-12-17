package design.patterns.behavioural.iterator;

import java.util.Iterator;

public class Playlist implements Iterable<String> {
    private String[] songs = {"Song A", "Song B", "Song C"};

    public Iterator<String> iterator() {
        return new PlaylistIterator(songs);
    }
}
