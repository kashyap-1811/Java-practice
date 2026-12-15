package collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;

class QueueDeque {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();

        deque.addFirst("A");
        deque.addLast("B");
        deque.addLast("C");

        System.out.println(deque.pollFirst()); // A
        System.out.println(deque.pollLast());  // C

    }
}