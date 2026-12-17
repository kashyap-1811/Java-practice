package design.patterns.behavioural.observer;

public class Main {
    public static void main(String[] args) {
        User raju = new User("raju");
        User john = new User("john");
        User kashyap = new User("kashyap");

        Channel chaicode = new Channel("chaicode");
        Channel gta = new Channel("gta");

        chaicode.subscribe(raju);
        chaicode.subscribe(kashyap);

        gta.subscribe(john);

        chaicode.notify("Java course");
        gta.notify("GTA VII Launch date");

        chaicode.unsubscribe(raju);
        chaicode.notify("Java2 course");
    }
}
