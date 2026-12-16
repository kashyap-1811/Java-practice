package multithreading.executor;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Callable<Integer> task = () -> {
            return 1 + 2 + 3 + 4;
        };

        ExecutorService executorService = Executors.newFixedThreadPool(5);

        Future<Integer> future = executorService.submit(task);
        System.out.println(future.get());

        FutureTask<Integer> futureTask = new FutureTask<>(() -> 10 + 20);
        new Thread(futureTask).start();
        System.out.println(futureTask.get());

        executorService.shutdown();
    }
}
