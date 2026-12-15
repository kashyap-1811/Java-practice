package collections.map;

import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}

class LRUDemo {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "C++");

        System.out.println(cache); // {1=Java, 2=Python, 3=C++}

        cache.get(1); // Access key 1: Java

        System.out.println(cache); // {2=Python, 3=C++, 1=Java}

        cache.put(4, "JavaScript");

        System.out.println(cache); // {3=C++, 1=Java, 4=JavaScript}
    }
}