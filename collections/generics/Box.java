package collections.generics;

import java.util.ArrayList;
import java.util.List;

class Box<T> {
    T value;

    Box(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
    void setValue(T value) {
        this.value = value;
    }
}

class GenericsExample {
    public static void main(String[] args) {
        Box<Integer> box = new Box<>(1);
        Box<String> box2 = new Box<>("Kashyap");
        Box<List<Integer>> box3 = new Box<>(new ArrayList<>(List.of(1, 2, 3)));

        System.out.println(box.getValue());
        System.out.println(box2.getValue());
        System.out.println(box3.getValue());
    }
}