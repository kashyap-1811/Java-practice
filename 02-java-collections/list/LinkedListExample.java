/*
Internal structure of LinkedList
class Node<E> {
    E item;       // Data
    Node<E> next; // Pointer to next
    Node<E> prev; // Pointer to previous
}
*/

import java.util.LinkedList;

import java.util.LinkedList;

class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("A");
        list.add("B");
        list.add("C");

        list.addFirst("Start");
        list.addLast("End");

        System.out.println(list.get(2));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());

        list.remove("B");
        list.removeLast();

        System.out.println(list.contains("C"));

        System.out.println(list);
    }
}