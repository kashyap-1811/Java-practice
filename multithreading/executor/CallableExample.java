package multithreading.executor;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureTask<Integer> futureTask = new FutureTask<>(() -> 10 + 20);
        new Thread(futureTask).start();
        System.out.println(futureTask.get());
    }
}
