package collections.set;

import java.util.HashSet;
import java.util.Set;

class HashSetExample {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);

        System.out.println(set);

        for (Integer i : set)
            System.out.println(i);
    }
}