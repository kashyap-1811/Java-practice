import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class LinkedHashSetExample {
    public static void main(String[] args) {
        Set<Integer> numbers = new LinkedHashSet<Integer>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println(numbers);

        // set operations
        Set<Integer> s1 = new LinkedHashSet<>(List.of(10, 20, 30));
        Set<Integer> s2 = new LinkedHashSet<>(List.of(20, 30, 40));

        // Union
        Set<Integer> union = new LinkedHashSet<>(s1);
        union.addAll(s2);
        System.out.println(union);

        // Intersection
        Set<Integer> intersection = new LinkedHashSet<>(s1);
        intersection.retainAll(s2);
        System.out.println(intersection);

        // Difference
        Set<Integer> difference = new LinkedHashSet<>(s1);
        difference.removeAll(s2);
        System.out.println(difference);
    }
}