package multithreading.executor;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicExample {
    private static AtomicInteger atomicCounter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            atomicCounter.incrementAndGet();
            System.out.println(
                    "Atomic Counter: " + atomicCounter.get() + " by "
                            + Thread.currentThread().getName());
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
