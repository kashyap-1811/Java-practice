package multithreading.daemon;

public class HealthMonitor implements Runnable {
    private volatile boolean running = true;

    @Override
    public void run() {
        while (running) {
            System.out.println(
                    "[" + Thread.currentThread().getName()
                            + "] Application is healthy"
            );

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Monitoring Interrupted");
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Monitor is shutting down");
    }

    public void stop() {
        running = false;
    }
}
