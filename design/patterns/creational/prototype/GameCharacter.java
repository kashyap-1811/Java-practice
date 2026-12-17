package design.patterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter {
    private String name;
    private List<String> weapons = new ArrayList<>();

    private GameCharacter() {
    }

    public GameCharacter(String name) {
        System.out.println("Loading GameCharacter " + name + "....(slow)");
        this.name = name;
    }

    public GameCharacter copy() {
        GameCharacter clone = new GameCharacter();
        clone.name = this.name;
        clone.weapons = new ArrayList<>(this.weapons);
        return clone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addWeapons(String weapon) {
        weapons.add(weapon);
    }

    public List<String> getWeapons() {
        return weapons;
    }

    @Override
    public String toString() {
        return "name: " + name + ", weapons: " + weapons;
    }
}
