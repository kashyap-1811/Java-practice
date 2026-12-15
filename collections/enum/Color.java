package collections.enums;

import java.util.Random;

enum Color {
    VIOLET,
    INDIGO,
    BLUE,
    GREEN,
    YELLOW,
    ORANGE,
    RED;
}

class EnumDemo {
    public static void main(String[] args) {
        Color[] colors = Color.class.getEnumConstants();
        for (Color color : colors) {
            System.out.print(color + " ");
        }

        System.out.println("\n/* ---------------- */");

        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int index = random.nextInt(colors.length);
            System.out.println(colors[index]);
        }
    }
}