
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> {

    private final int capacity;

    private final LinkedHashMap<K, V> cache;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be positive"
            );
        }

        this.capacity = capacity;

        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(
                    Map.Entry<K, V> eldest) {
                return size() > LRUCache.this.capacity;
            }
        };
    }

    public V get(K key) {
        return cache.get(key);
    }

    public void put(K key, V value) {
        cache.put(key, value);
    }

    public void display() {
        System.out.println("Cache: " + cache);
    }

    public static void main(String[] args) {

        LRUCache<Integer, String> cache =
                new LRUCache<>(3);

        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "Spring");

        cache.display();

        // Access key 1
        cache.get(1);

        // Insert new data
        cache.put(4, "MySQL");

        cache.display();
    }
}
