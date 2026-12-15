package multithreading.daemon;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        HealthMonitor monitor = new HealthMonitor();
        Thread t = new Thread(monitor);

        t.setDaemon(true);
        t.start();

        // Let monitoring run for 7 seconds
        Thread.sleep(7000);

        // Stop monitoring
        monitor.stop();

        t.join();

        System.out.println("Main thread completed");
    }
}
