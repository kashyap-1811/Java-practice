package collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

class LinkedHashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new LinkedHashMap<>(10, 0.75f, true);

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "JavaScript");

        System.out.println(map);
        map.get(3);
        System.out.println(map);
    }
}