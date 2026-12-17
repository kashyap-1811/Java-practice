package design.patterns.creational.builder;

public class Main {
    public static void main(String[] args) {
        Pizza p1 = new Pizza.Builder(20)
                .cheese()
                .panner()
                .build();

        Pizza p2 = new Pizza.Builder(10)
                .olive()
                .build();

        System.out.println(p1);
        System.out.println(p2);
    }
}
