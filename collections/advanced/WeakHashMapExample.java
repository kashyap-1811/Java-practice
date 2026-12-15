package collections.advanced;

import java.util.WeakHashMap;

class WeakHashMapExample {
    public static void main(String[] args) {
        WeakHashMap<String, String> map = new WeakHashMap<>();

        String key1 = new String("A");
        String key2 = new String("B");

        map.put(key1, "Apple");
        map.put(key2, "Banana");

        System.out.println("Before GC: " + map);

        key1 = null;  // key1 no longer strongly referenced
        System.gc();  // suggest garbage collection

        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        System.out.println("After GC: " + map);
    }
}