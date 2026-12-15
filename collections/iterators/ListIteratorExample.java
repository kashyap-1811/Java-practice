package collections.iterators;

import java.util.ArrayList;
import java.util.ListIterator;

class ListIteratorExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        ListIterator<String> listItr = list.listIterator();

        // Forward iteration
        System.out.println("Forward:");
        while(listItr.hasNext()) {
            System.out.println(listItr.next());
        }

        // Backward iteration
        System.out.println("Backward:");
        while(listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }
    }
}