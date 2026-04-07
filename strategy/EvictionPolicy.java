package strategy;

public interface EvictionPolicy {
    void keyAccessed(String key);
    String evictKey();
    void removeKey(String key);
}