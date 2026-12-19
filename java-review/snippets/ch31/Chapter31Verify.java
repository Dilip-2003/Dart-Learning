import java.util.*;

class MutableKey {
    int id;
    MutableKey(int id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof MutableKey k && this.id == k.id);
    }
    @Override
    public int hashCode() { return Objects.hashCode(id); }
}

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxSize;

    LruCache(int maxSize) {
        super(16, 0.75f, true); // accessOrder = true
        this.maxSize = maxSize;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxSize;
    }
}

public class Chapter31Verify {
    public static void main(String[] args) {
        System.out.println("=== Mutable Key Bug ===");
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey(1);
        map.put(key, "Record-1");
        System.out.println("Before mutation: " + map.get(key));
        key.id = 2; // hashCode changed!
        System.out.println("After mutation:  " + map.get(key));
        System.out.println("Lookup new(1):   " + map.get(new MutableKey(1)));

        System.out.println("=== HashMap Spreading Formula ===");
        int h = "Java".hashCode();
        int spread = h ^ (h >>> 16);
        int idx = (16 - 1) & spread;
        System.out.println("hash('Java')=" + h + ", spread=" + spread + ", idx(n=16)=" + idx);

        System.out.println("=== LinkedHashMap Access-Order LRU (cap=2) ===");
        LruCache<String, Integer> lru = new LruCache<>(2);
        lru.put("A", 1);
        lru.put("B", 2);
        lru.get("A");    // A becomes most-recently used; B is eldest
        lru.put("C", 3); // Evicts B
        System.out.println("LRU keys = " + lru.keySet());
    }
}
