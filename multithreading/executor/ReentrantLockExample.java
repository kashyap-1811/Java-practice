package multithreading.executor;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    private final Lock lock = new ReentrantLock();
    private int count = 0;

    public void increment() {
        lock.lock();
        try {
            count++;
            System.out.println(Thread.currentThread().getName() +
                    " count = " + count);
        } finally {
            lock.unlock(); // always release lock
        }
    }
}

class Main {
    public static void main(String[] args) {
        ReentrantLockExample example = new ReentrantLockExample();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++)
                example.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++)
                example.increment();
        });

        t1.start();
        t2.start();
    }
}

