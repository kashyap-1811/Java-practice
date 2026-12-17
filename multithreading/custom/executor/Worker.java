package multithreading.custom.executor;

/**
 * Worker thread wrapper that continuously consumes and executes {@link Task} instances
 * from a shared {@link TaskQueue} until shut down or interrupted.
 */
public class Worker {
    private final String workerId;
    private final TaskQueue queue;
    private volatile boolean running;
    private final ExecutorStats executorStats;
    private Thread thread;

    /**
     * Creates a new worker bound to the given task queue and stats collector.
     *
     * @param workerId      unique identifier for logging
     * @param queue         shared blocking queue from which tasks are consumed
     * @param executorStats shared execution statistics
     */
    Worker(String workerId, TaskQueue queue, ExecutorStats executorStats) {
        this.workerId = workerId;
        this.queue = queue;
        this.running = true;
        this.executorStats = executorStats;
    }

    /**
     * Starts the underlying worker thread and begins polling the shared queue.
     * Task {@link IllegalStateException}s are caught so a single failing task does not
     * terminate the worker thread.
     */
    public void start() {
        thread = new Thread(() -> {
            while (running) {
                try {
                    Task task = queue.take();

                    if (task == null) {
                        continue;
                    }

                    // Exit gracefully once all preceding tasks have been drained.
                    if ("POISON-PILL".equals(task.getTaskName())) {
                        break;
                    }

                    task.changeStatus(TaskStatus.RUNNING);
                    System.out.println(workerId + ": WORKING on : " + task.getTaskName());

                    try {
                        task.run();
                    } catch (IllegalStateException ex) {
                        task.changeStatus(TaskStatus.FAILED);
                        executorStats.incrementFailed();
                        System.out.println(workerId + ": FAILED on : " + task.getTaskName());
                        continue;
                    }

                    task.changeStatus(TaskStatus.FINISHED);
                    executorStats.incrementFinished();
                    System.out.println(workerId + ": FINISHED : " + task.getTaskName());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        thread.start();
    }

    /**
     * Signals the worker to stop and interrupts its underlying thread.
     */
    public void stop() {
        running = false;
        if (thread != null) {
            thread.interrupt();
        }
    }

    /**
     * Waits for this worker's thread to terminate.
     *
     * @throws InterruptedException if the calling thread is interrupted while waiting
     */
    public void join() throws InterruptedException {
        if (thread != null) {
            thread.join();
        }
    }

    public String getWorkerId() {
        return workerId;
    }
}
