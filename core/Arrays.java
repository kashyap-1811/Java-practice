package core;

import java.util.Arrays;
import java.util.Collections;

class Array {
    public static void main(String[] args) {
        int[][] jagged = new int[3][];
        jagged[0] = new int[]{1, 2, 3};
        jagged[1] = new int[]{4, 5};
        jagged[2] = new int[]{7, 8, 9, 10};

        for (var j : jagged) {
            for (var i : j)
                System.out.print(i + " ");
            System.out.println();
        }

        System.out.println(Arrays.deepToString(jagged));

        Integer[] numbers = {9, 3, 1, 45, 14, -1, 0, 53, -11, -99};
        Arrays.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending sort: " + Arrays.toString(numbers));

        Arrays.sort(numbers);
        System.out.println("Ascending sort: " + Arrays.toString(numbers));

        System.out.println(numbers);

        System.out.println("BinarySearch: " + Arrays.binarySearch(numbers, 45));// passing object in sout prints objectId/hashcode
    }
}

class ArrayCopy {
    public static void main(String[] args) {
        Integer[] numbers = {9, 3, 1, 45, 14, -1, 0, 53, -11, -99};
        Integer[] copy = new Integer[numbers.length];

        // method 1:
        System.arraycopy(numbers, 0, copy, 0, numbers.length);
        System.out.println(Arrays.toString(copy));

        // method 2:
        Integer[] copy2 = Arrays.copyOf(numbers, numbers.length);
        System.out.println(Arrays.toString(copy2));

        System.out.println(Arrays.equals(numbers, copy2));

        numbers[1] = 90;
        System.out.println(Arrays.toString(numbers));

        Integer[] range = Arrays.copyOfRange(numbers, 0, numbers.length / 2);
        System.out.println(Arrays.toString(range));
    }
}
