package multithreading.executor;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorMethodsExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // 1. submit
        executor.submit(() -> {
            System.out.println("Runnable task running by " + Thread.currentThread().getName());
        });

        // 2. invokeAll
        Callable<String> task1 = () -> "Task1 Done";
        Callable<String> task2 = () -> "Task2 Done";

        List<Future<String>> futures = executor.invokeAll(List.of(task1, task2));
        for (var f : futures) {
            System.out.println(f.get());
        }

        // 3. check if executor is shutdown
        System.out.println("Executor ShutDown ?: " + executor.isShutdown());

        // 4. Shutdown executor
        executor.shutdown();
        System.out.println("Executor shutdown called");

        // 5. Check if all tasks are terminated
        while (!executor.isTerminated()) ;
        System.out.println("Is executor terminated? " + executor.isTerminated());
    }
}
