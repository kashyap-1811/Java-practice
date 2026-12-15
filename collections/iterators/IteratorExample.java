package collections.iterators;

import java.util.ArrayList;
import java.util.Iterator;

class IteratorExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println(list);

        Iterator<String> itr = list.iterator();
        while (itr.hasNext()) {
            String lang = itr.next();

            if (lang.equals("Java")) {
                itr.remove();
            } else
                System.out.println(lang);
        }

        System.out.println(list);
    }
}
