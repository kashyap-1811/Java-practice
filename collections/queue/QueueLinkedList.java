package collections.queue;

import java.util.LinkedList;
import java.util.Queue;

class QueueLinkedList {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("Java");
        queue.offer("Python");
        queue.offer("C++");

        System.out.println(queue.poll()); // Java
        System.out.println(queue.peek()); // Python

    }
}