package multithreading.custom.executor;

/**
 * Entry point demonstrating {@link CustomExecutor} with 3 workers, a bounded queue
 * of capacity 5, 15 submitted tasks, graceful shutdown, and final metrics reporting.
 */
public class Main {
    /**
     * Submits 15 simulated tasks at 100ms intervals, initiates graceful shutdown,
     * waits for all pending tasks to complete, and prints execution statistics.
     *
     * @param args command-line arguments (unused)
     * @throws InterruptedException if interrupted while sleeping or awaiting termination
     */
    public static void main(String[] args) throws InterruptedException {
        CustomExecutor executor = new CustomExecutor(3, 5);

        for (int i = 0; i < 15; i++) {
            executor.submit(new Task("Task-" + i));
            Thread.sleep(100);
        }

        executor.close();
        executor.awaitTermination();
        System.out.println("\n------------------------------");
        System.out.println(executor.getStats());
        System.out.println("------------------------------");
        System.out.println("Main ends");
    }
}
