import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache {
    public static void main(String[] args) {
        Map<Integer, String> cache =
            new LinkedHashMap<Integer, String>(3, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(
                        Map.Entry<Integer, String> eldest) {
                    return size() > 3;
                }
            };

        cache.put(1, "Page A");
        cache.put(2, "Page B");
        cache.put(3, "Page C");

        cache.get(1);
        cache.put(4, "Page D");

        System.out.println("Cache: " + cache);
    }
}
