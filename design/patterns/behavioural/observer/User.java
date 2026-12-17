package design.patterns.behavioural.observer;

public class User implements Subscriber {
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void notify(String message) {
        System.out.println(this.name + ": " + message);
    }
}
