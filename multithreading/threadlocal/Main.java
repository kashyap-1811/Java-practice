package multithreading.threadlocal;

public class Main {
    public static void main(String[] args) {
        Object lock = new Object();

        Runnable requestTask = () -> {
            String threadName = Thread.currentThread().getName();

            String requestId = "REQ-" + threadName;
            String userId = "USER-" + threadName;

            try {
                RequestContext.set(requestId, userId);

                Thread.sleep(1000);

                RequestContext.RequestDetails context = RequestContext.get();

                synchronized (lock) {
                    System.out.println("Thread Name: " + threadName);
                    System.out.println("Request Id: " + context.requestId());
                    System.out.println("User Id: " + context.userId());
                    System.out.println("TimeStamp: " + context.timestamp());
                    System.out.println("---------------------");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                RequestContext.clear();
            }
        };

        Thread t1 = new Thread(requestTask, "1");
        Thread t2 = new Thread(requestTask, "2");
        Thread t3 = new Thread(requestTask, "3");

        t1.start();
        t2.start();
        t3.start();
    }
}
