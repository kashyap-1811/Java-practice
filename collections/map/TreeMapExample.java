package collections.map;

import java.util.Map;
import java.util.TreeMap;

class TreeMapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new TreeMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println(map);
        System.out.println(map.get(2));  // Access element
        System.out.println(map);
    }
}