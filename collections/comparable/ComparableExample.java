package collections.comparable;

import java.util.Arrays;

class StudentComparableExample implements Comparable<StudentComparableExample> {
    String name;

    StudentComparableExample(String name) {
        this.name = name;
    }

    /*
    Return values:
        Negative → this < obj
        Zero → this == obj
        Positive → this > obj
     */
    @Override
    public int compareTo(StudentComparableExample o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return name;
    }
}

class ComparableDemo {
    public static void main(String[] args) {
        StudentComparableExample[] s1 = {new StudentComparableExample("B"),
                                        new StudentComparableExample("A"),
                                        new StudentComparableExample("X"),
                                        new StudentComparableExample("Y")
        };

        Arrays.sort(s1);
        for (StudentComparableExample s : s1) {
            System.out.println(s);
        }
    }
}