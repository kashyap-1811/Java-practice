package multithreading.basics;

class ThreadClass extends Thread {
    @Override
    public void run() {
        System.out.println("Inside thread");
    }
}

class RunnableClass implements Runnable {
    @Override
    public void run() {
        System.out.println("Inside runnable");
    }
}

class ThreadClassDemo {
    public static void main(String[] args) {
        ThreadClass t = new ThreadClass();
        t.start();

        Thread r = new Thread(new RunnableClass());
        r.start();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 50; i++)
                System.out.println("Inside T1: " + i);
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 50; i++)
                System.out.println("Inside T2: " + i);
        });

        t1.start();
        t2.start();
    }
}