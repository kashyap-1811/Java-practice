package multithreading.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        // Create a thread pool with 3 threads
        ExecutorService executor1 = Executors.newFixedThreadPool(3);
        ExecutorService executor2 = Executors.newFixedThreadPool(3);

        // Submit 5 tasks
        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            executor1.submit(() -> {
                System.out.println("Executing Task " +
                        taskId + " by " + Thread.currentThread().getName());
            });
        }

        // Submit 5 tasks
        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            executor2.submit(() -> {
                System.out.println("Executing Task " +
                        taskId + " by " + Thread.currentThread().getName());
            });
        }

        executor1.shutdown(); // Stop accepting new tasks
        executor2.shutdown();
    }
}

