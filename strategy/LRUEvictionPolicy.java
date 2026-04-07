package strategy;

import java.util.LinkedHashSet;

public class LRUEvictionPolicy implements EvictionPolicy {

    private final LinkedHashSet<String> accessOrder;

    public LRUEvictionPolicy() {
        this.accessOrder = new LinkedHashSet<>();
    }

    @Override
    public void keyAccessed(String key) {
        accessOrder.remove(key);
        accessOrder.add(key);
    }

    @Override
    public String evictKey() {
        String leastRecentlyUsed = accessOrder.iterator().next();
        accessOrder.remove(leastRecentlyUsed);
        return leastRecentlyUsed;
    }

    @Override
    public void removeKey(String key) {
        accessOrder.remove(key);
    }
}