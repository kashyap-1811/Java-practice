package core;

import java.util.StringJoiner;

class StringsJoiner {
    public static void main(String[] args) {
        StringJoiner joiner = new StringJoiner(" | ", "[ ", " ]");
        joiner.add("Java");
        joiner.add("C++");
        joiner.add("Python");
        System.out.println(joiner.toString());

        String[] languages = {"Java", "Python", "C++"};
        System.out.println(String.join(", ", languages));
    }
}