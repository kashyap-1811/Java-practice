package design.patterns.behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class Channel {
    private String channelName;
    private List<Subscriber> subscribers = new ArrayList<>();

    public Channel(String channelName) {
        this.channelName = channelName;
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void notify(String message) {

        for (var s : subscribers) {
            s.notify(channelName + " has new message: " + message);
        }

        System.out.println();
    }
}
