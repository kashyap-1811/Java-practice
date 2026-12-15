package multithreading.concurrency;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        OrderQueue orderQueue = new OrderQueue();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 20; i++) {
                    orderQueue.produce(i);
                    Thread.sleep(200);
                }

                // poison pill
                orderQueue.produce(-1);
                orderQueue.produce(-1);
                orderQueue.produce(-1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer1 = new Thread(() -> {
            try {
                while (true) {
                    int item = orderQueue.consume();

                    if (item == -1)
                        break;

                    Thread.sleep(500);
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer1");

        Thread consumer2 = new Thread(() -> {
            try {
                while (true) {
                    int item = orderQueue.consume();

                    if (item == -1)
                        break;

                    Thread.sleep(500);
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer2");

        Thread consumer3 = new Thread(() -> {
            try {
                while (true) {
                    int item = orderQueue.consume();

                    if (item == -1)
                        break;

                    Thread.sleep(500);
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer3");

        producer.start();
        consumer1.start();
        consumer2.start();
        consumer3.start();

        producer.join();
        consumer1.join();
        consumer2.join();
        consumer3.join();

        System.out.println("All orders processed!");
    }
}
