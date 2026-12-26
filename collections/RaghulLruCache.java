package collections;

import java.util.LinkedHashMap;
import java.util.Map;

/** Mini project: a cache that forgets the least recently used entry. */
public class RaghulLruCache<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 1L;
    private final int limit;

    public RaghulLruCache(int limit) {
        super(16, 0.75f, true); // true = order by access
        this.limit = limit;
    }

    @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > limit; }

    public static void main(String[] args) {
        RaghulLruCache<String, Integer> cache = new RaghulLruCache<>(2);
        cache.put("home", 1);
        cache.put("about", 2);
        cache.get("home");
        cache.put("contact", 3); // drops "about"
        System.out.println(cache);
    }
}
