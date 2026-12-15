package collections.map;

import java.util.HashMap;
import java.util.Map;

class HashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<Integer, String>();

        map.put(1, "Kashyap");
        map.put(2, "Diya");
        map.put(3, "Palak");
        map.put(4, "Gopal");
        map.putIfAbsent(5, "Yagnadeep");

        System.out.println(map);
        System.out.println(map.get(2));  // Diya
        System.out.println(map.containsKey(6));  // false
        System.out.println(map.containsValue("Rahul")); // false

        map.remove(2);
        System.out.println(map);

        map.replace(3, "Diya");
        map.replace(4, "Gopal", "Rahul");
        System.out.println(map);

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}