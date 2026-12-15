package collections.list;

import java.util.Stack;

class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        System.out.println(stack);

        stack.remove(1);
        System.out.println(stack);
    }
}