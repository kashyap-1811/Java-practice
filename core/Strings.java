package core;

class Strings {
    public static void main(String[] args) {
        String name = "Kashyap Rupareliya";

        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.substring(0, 7));
        System.out.println(name.substring(8));

        int num = 100;
        String str = String.valueOf(num); // "100"
        String str2 = Integer.toString(num); // "100"
        System.out.println(str);
        System.out.println(str2);
        System.out.println("Integer value " + (Integer.parseInt(str) + 90));

    }
}