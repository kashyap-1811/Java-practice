package design.patterns.creational.prototype;

public class Main {
    public static void main(String[] args) {
        GameCharacter g1 = new GameCharacter("G1");
        g1.addWeapons("Gun");
        g1.addWeapons("Pan");
        g1.addWeapons("Grenade");

        GameCharacter g2 = g1.copy();
        g2.addWeapons("AK");

        System.out.println(g1);
        System.out.println(g2);
        System.out.println(g1 == g2);
        System.out.println(g1.getWeapons() == g2.getWeapons());
    }
}
