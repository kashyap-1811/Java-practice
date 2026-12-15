package multithreading.concurrency;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 3;

    public synchronized void produce(int order) throws InterruptedException {
        while (queue.size() == capacity) {
            System.out.println("Queue is full, Producer is waiting");
            wait();
        }

        queue.offer(order);
        System.out.println("Producer " + order + " has been produced");
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.size() == 0) {
            System.out.println("Queue is empty, Consumer is waiting");
            wait();
        }

        int order = queue.poll();
        System.out.println(Thread.currentThread().getName() + " got order: " + order);
        notifyAll();

        return order;
    }
}
