package collections.advanced;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigationMapExample {
    public static void main(String[] args) {
        NavigableMap<Integer, String> map = new TreeMap<>();

        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");

        System.out.println("Map: " + map);

        System.out.println("lowerKey(20): " + map.lowerKey(20));   // 10
        System.out.println("floorKey(20): " + map.floorKey(20));   // 20
        System.out.println("ceilingKey(25): " + map.ceilingKey(25)); // 30
        System.out.println("higherKey(30): " + map.higherKey(30)); // 40

        System.out.println("Descending Map: " + map.descendingMap());
    }
}
