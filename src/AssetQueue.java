import java.util.*;

public class AssetQueue {

    private Queue<Asset> queue;
    private Map<String, Asset> assetMap;
    private List<String> assetNames;
    private boolean[][] adjacencyMatrix;

    public AssetQueue() {

        queue = new LinkedList<>();
        assetMap = new HashMap<>();
        assetNames = new ArrayList<>();
        adjacencyMatrix = new boolean[100][100];
    }

    public void addAsset(Asset asset) {

        queue.add(asset);
        assetMap.put(asset.getName(), asset);

        if (!assetNames.contains(asset.getName())) {
            assetNames.add(asset.getName());
        }
    }

    public void removeAsset(String name) {

        Asset target = assetMap.get(name);

        if (target != null) {
            queue.remove(target);
            assetMap.remove(name);
        }
    }

    public Asset retrieveAsset() {

        Asset removed = queue.poll();

        if (removed != null) {
            assetMap.remove(removed.getName());
        }

        return removed;
    }

    public int getQueueSize() {
        return queue.size();
    }

    public Queue<Asset> getQueue() {
        return new LinkedList<>(queue);
    }

    public Set<String> getAssetNames() {
        return new HashSet<>(assetMap.keySet());
    }

    public Map<String, Asset> getAssetMap() {
        return new HashMap<>(assetMap);
    }

    public PriorityQueue<Asset> getPriorityQueue() {

        PriorityQueue<Asset> pq = new PriorityQueue<>(
                (a, b) -> b.getQuantity() - a.getQuantity());

        pq.addAll(queue);

        return pq;
    }

    public TreeSet<Asset> getAssetTree() {

        TreeSet<Asset> tree = new TreeSet<>();

        tree.addAll(queue);

        return tree;
    }

    public List<Asset> getSortedAssets() {

        List<Asset> sorted = new ArrayList<>(queue);

        Collections.sort(sorted);

        return sorted;
    }

    public void addDependency(String assetName1, String assetName2) {

        int index1 = assetNames.indexOf(assetName1);
        int index2 = assetNames.indexOf(assetName2);

        if (index1 != -1 && index2 != -1) {
            adjacencyMatrix[index1][index2] = true;
        }
    }

    public boolean canRetrieveAsset(String assetName) {

        int index = assetNames.indexOf(assetName);

        if (index == -1) {
            return false;
        }

        for (int j = 0; j < assetNames.size(); j++) {

            if (adjacencyMatrix[index][j]) {

                String dependencyName = assetNames.get(j);

                if (assetMap.containsKey(dependencyName)) {
                    return false;
                }
            }
        }

        return true;
    }
}