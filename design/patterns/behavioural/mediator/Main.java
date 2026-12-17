package design.patterns.behavioural.mediator;

public class Main {
    public static void main(String[] args) {
        ChatRoom room = new ChatRoom();
        User amit = new User("Amit", room);
        User priya = new User("Priya", room);
        User rahul = new User("Rahul", room);

        amit.send("Hi everyone!");
        priya.send("Hello Amit");
    }
}
