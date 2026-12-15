package collections.comparable;

import java.util.Arrays;

class StudentComparatorExample {
    private String name;

    StudentComparatorExample(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

class ComparatorExample {
    public static void main(String[] args) {
        StudentComparatorExample[] s1 = {
                new StudentComparatorExample("B"),
                new StudentComparatorExample("A"),
                new StudentComparatorExample("X"),
                new StudentComparatorExample("Y")
        };

        Arrays.sort(s1, (a, b) -> {
            return a.toString().compareTo(b.toString());
        });

        for (StudentComparatorExample s : s1) {
            System.out.println(s);
        }
    }
}