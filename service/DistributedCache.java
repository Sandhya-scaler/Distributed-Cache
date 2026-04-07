package service;

import model.CacheNode;
import strategy.DistributionStrategy;

import java.util.List;

public class DistributedCache {

    private final List<CacheNode> nodes;
    private final DistributionStrategy distributionStrategy;
    private final DatabaseService databaseService;

    public DistributedCache(List<CacheNode> nodes,
                            DistributionStrategy distributionStrategy,
                            DatabaseService databaseService) {
        this.nodes = nodes;
        this.distributionStrategy = distributionStrategy;
        this.databaseService = databaseService;
    }

    public String get(String key) {
        int nodeIndex = distributionStrategy.getNodeIndex(key, nodes.size());
        CacheNode node = nodes.get(nodeIndex);

        String value = node.get(key);

        // cache miss
        if (value == null) {
            System.out.println("Cache MISS for key: " + key);

            value = databaseService.get(key);

            if (value != null) {
                node.put(key, value);
            }
        } else {
            System.out.println("Cache HIT for key: " + key);
        }

        return value;
    }

    public void put(String key, String value) {
        int nodeIndex = distributionStrategy.getNodeIndex(key, nodes.size());
        CacheNode node = nodes.get(nodeIndex);

        node.put(key, value);

        // write-through assumption
        databaseService.put(key, value);
    }
}