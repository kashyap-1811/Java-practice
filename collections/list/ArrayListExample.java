package collections.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

class ArrayListExample {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(1, 30); // add at index 1

        System.out.println(list.get(1));

        list.set(1, 40);
        System.out.println(list.get(1));

        list.remove(1); // by index

        System.out.println(list.contains(20));

        System.out.println(Arrays.toString(list.toArray()));

        // iterator
        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.print(itr.next());
            System.out.print(" ");
        }
        System.out.println();


    }
}