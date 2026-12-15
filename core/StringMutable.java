package core;

class StringMutable {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder();
        s.append("Hello");
        s.append("!");
        System.out.println(s.toString());

        StringBuffer sb = new StringBuffer();
        sb.append("Hello");
        sb.append("!");
        System.out.println(sb);

        String name = "Kashyap";
        int age = 21;
        double salary = 20000.1;

        System.out.println(String.format("Name: %s, age: %s, salary: %.2f", name, age, salary));
        System.out.printf("Name: %s, age: %s, salary: %.2f\n", name, age, salary);
    }
}