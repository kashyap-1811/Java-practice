package design.patterns.creational.singleton;

public class ThreadSafeSingleton {
    private volatile ThreadSafeSingleton threadSafeSingleton; // volatile: every thread sees the latest value

    private ThreadSafeSingleton() {
    }

    public ThreadSafeSingleton getThreadSafeSingleton() {
        if (threadSafeSingleton == null) {
            synchronized (this) {
                if (threadSafeSingleton == null) {
                    threadSafeSingleton = new ThreadSafeSingleton();
                }
            }
        }

        return threadSafeSingleton;
    }
}
