package collections.set;

import java.util.TreeSet;

class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);
        System.out.println(set);

        System.out.println(set.ceiling(20)); // x >= 20
        System.out.println(set.floor(20)); // x <= 20
        System.out.println(set.higher(20)); // x > 20
        System.out.println(set.lower(20)); // x < 20
        System.out.println(set.first()); // smallest element
        System.out.println(set.last()); // largest/last element
        System.out.println(set.pollFirst()); // remove + return smallest
        System.out.println(set.pollLast()); // remove + return largest
        System.out.println(set.subSet(20,30)); // [x, y)
        System.out.println(set.headSet(20)); // all x < 20
        System.out.println(set.tailSet(20)); // all x >= 20
        System.out.println(set.descendingSet()); // reverse order
    }
}
