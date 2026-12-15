package multithreading.basics;

class ThreadClass2 implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getId() + " is running");
    }
}

class ThreadClassMethods {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            new Thread(new ThreadClass2()).start();
        }
    }
}