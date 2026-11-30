import java.util.*;

public class AssetQueue {

    private Queue<Asset> queue;

    AdjacencyMatrix adjacencyMatrix;


    /**
     * Default Constructor: intializes queue
     */
    public AssetQueue() {
        queue = new LinkedList<>();
        adjacencyMatrix = new AdjacencyMatrix();
    }

    /**
     * Adds an asset to the queue.
     * Error check: does not add asset if provided asset is null
     * @param asset
     */
    public void addAsset(Asset asset) {
        if(asset != null) {
            queue.add(asset);
        }
        adjacencyMatrix.adjustMatrix(getAssetNames());

    }

    /**
     * Removes an asset from the queue by name.
     * @param name
     * @return true if object was removed, false if not
     */
    public void removeAsset(String name) {
        Iterator<Asset> current = queue.iterator();
        while (current.hasNext()) {
            if (current.next().getName().equals(name)) {
                current.remove();
                adjacencyMatrix.removeDependency(name);
                adjacencyMatrix.adjustMatrix(getAssetNames());

            }
        }
    }

    /**
     * Retrieves the asset at the front of the queue and removes it from the queue.
     * @return the head of the queue or null if the queue is empty
     */
    public Asset retrieveAsset() {

        if(queue.peek() != null) {
            if(canRetrieveAsset(queue.peek().getName())) {
                return queue.poll();
            } else {
                System.out.println("Asset cannot be retrieved due to a dependency.");
            }
        }
        return null;
    }

    /**
     * Returns the current size of the queue.
     * @return the number of elements in this collection
     */
    public int getQueueSize() {
        return queue.size();
    }

    /**
     * Returns a copy of the queue.
     * @return queue
     */
    public Queue<Asset> getQueue() {
        return queue;
    }


    /**
     * Returns a set of asset names in the queue.
     * @return
     */
    public Set<String> getAssetNames() {
        Set<String> names = new HashSet<>();
        for (Asset asset : queue) {
            names.add(asset.getName());
        }
        return names;
    }

    /**
     * Returns a map of asset names to assets in the queue.
     * @return
     */
    public Map<String, Asset> getAssetMap() {
        Map<String, Asset> map = new HashMap<>();

        for(Asset asset : queue) {
            map.put(asset.getName(), asset);
        }

        return map;
    }

    /**
     * Returns a priority queue of assets based on the quantity.
     * @return
     */
    public PriorityQueue<Asset> getPriorityQueue() {
        PriorityQueue<Asset> pq = new PriorityQueue<>(Comparator.comparingInt(Asset::getQuantity).reversed());
        pq.addAll(queue); // assuming 'queue' is your Queue<Asset>
        return pq;
    }

    /**
     * Returns a sorted set of assets based on asset name.
     * @return
     */
    public TreeSet<Asset> getAssetTree() {
        TreeSet<Asset> set = new TreeSet<>(Comparator.comparing(Asset::getName));
        set.addAll(queue);
        return set;
    }

    /**
     * Returns a list of assets sorted by name.
     * @return
     */
    public List<Asset> getSortedAssets() {
        List<Asset> list = new ArrayList<>(queue);
        list.sort(Comparator.comparing(Asset::getName));
        return list;
    }

    /**
     * Adds a dependency indicating dependee must be retrieved before dependent.
     * @param dependent
     * @param dependee
     */
    public void addDependency(String dependent, String dependee) {
        boolean containsDependent = false;
        boolean containsDependee = false;

        for (Asset asset : queue) {
            if(asset.getName().equals(dependee)) containsDependee = true;
            if(asset.getName().equals(dependent)) containsDependent = true;
        }

        if(containsDependee && containsDependent) {
            adjacencyMatrix.addDependnecies(dependent, dependee);
        } else {
            System.out.println("Error: either dependent or dependee do not exist in the queue.");
        }

    }

    /**
     * Checks if an asset can be retrieved based on dependencies.
     * @param assetName
     * @return
     */
    public boolean canRetrieveAsset(String assetName) {
        return adjacencyMatrix.checkConnectivity(assetName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");

        for(Asset asset : queue) {
            stringBuilder.append(asset + ", ");
        }
        stringBuilder.append("]");

        return stringBuilder.toString();

    }


    /**
     * Returns the Asset at the top
     * @return
     */
    public Asset peek() {
        return queue.peek();
    }
}
