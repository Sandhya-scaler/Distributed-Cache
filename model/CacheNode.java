package model;

import strategy.EvictionPolicy;

import java.util.HashMap;
import java.util.Map;

public class CacheNode {

    private final int capacity;
    private final Map<String, String> storage;
    private final EvictionPolicy evictionPolicy;

    public CacheNode(int capacity, EvictionPolicy evictionPolicy) {
        this.capacity = capacity;
        this.evictionPolicy = evictionPolicy;
        this.storage = new HashMap<>();
    }

    public String get(String key) {
        if (!storage.containsKey(key)) {
            return null;
        }

        evictionPolicy.keyAccessed(key);
        return storage.get(key);
    }

    public void put(String key, String value) {

        // update existing key
        if (storage.containsKey(key)) {
            storage.put(key, value);
            evictionPolicy.keyAccessed(key);
            return;
        }

        // evict if full
        if (storage.size() >= capacity) {
            String keyToEvict = evictionPolicy.evictKey();
            storage.remove(keyToEvict);
        }

        storage.put(key, value);
        evictionPolicy.keyAccessed(key);
    }
}