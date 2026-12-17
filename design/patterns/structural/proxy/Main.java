package design.patterns.structural.proxy;

public class Main {
    public static void main(String[] args) {
        Internet internet = new InternetProxy();

        internet.open("games.com");
        internet.open("github.com");
    }
}
