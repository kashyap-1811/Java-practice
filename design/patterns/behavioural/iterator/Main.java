package design.patterns.behavioural.iterator;

import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        // Way 1: for-each loop (Java uses the iterator for you)
        for (String song : playlist) {
            System.out.println("Playing " + song);
        }

        // Way 2: the same thing, written by hand
        Iterator<String> it = playlist.iterator();
        while (it.hasNext()) {
            System.out.println("Again: " + it.next());
        }
    }
}
