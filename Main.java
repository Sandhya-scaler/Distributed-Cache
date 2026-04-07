import java.util.ArrayList;
import java.util.List;
import model.CacheNode;
import service.DatabaseService;
import service.DistributedCache;
import strategy.LRUEvictionPolicy;
import strategy.ModuloDistributionStrategy;

public class Main {

    public static void main(String[] args) {

        int numberOfNodes = 3;
        int capacityPerNode = 2;

        List<CacheNode> nodes = new ArrayList<>();

        for (int i = 0; i < numberOfNodes; i++) {
            nodes.add(new CacheNode(capacityPerNode, new LRUEvictionPolicy()));
        }

        DistributedCache distributedCache = new DistributedCache(
                nodes,
                new ModuloDistributionStrategy(),
                new DatabaseService()
        );

        distributedCache.put("A", "Apple");
        distributedCache.put("B", "Ball");
        distributedCache.put("C", "Cat");
        distributedCache.put("D", "Dog");

        System.out.println(distributedCache.get("A"));
        System.out.println(distributedCache.get("B"));
        System.out.println(distributedCache.get("C"));
        System.out.println(distributedCache.get("D"));
        System.out.println(distributedCache.get("X"));
    }
}