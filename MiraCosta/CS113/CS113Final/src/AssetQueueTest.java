import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class AssetQueueTest {

    private AssetQueue assetQueue;

    @BeforeEach
    void setup() {
        assetQueue = new AssetQueue();
    }

    @Test
    void testAddAsset() {
        Asset asset = new Asset("A", 5);
        assetQueue.addAsset(asset);
        assertEquals(1, assetQueue.getQueueSize());
        assertEquals("A", assetQueue.peek().getName());
        assertEquals(5, assetQueue.peek().getQuantity());
    }

    @Test
    void testAddNullAsset() {
        assetQueue.addAsset(null);
        assertEquals(0, assetQueue.getQueueSize()); // Should ignore null
    }

    @Test
    void testRemoveAsset() {
        assetQueue.addAsset(new Asset("A", 5));
        assetQueue.removeAsset("A");
        assertEquals(0, assetQueue.getQueueSize());
    }

    @Test
    void testRemoveNonexistentAsset() {
        assetQueue.addAsset(new Asset("A", 5));
        assetQueue.removeAsset("B"); // Nothing to remove
        assertEquals(1, assetQueue.getQueueSize());
    }

    @Test
    void testRetrieveAssetWithoutDependency() {
        assetQueue.addAsset(new Asset("A", 5));
        Asset retrieved = assetQueue.retrieveAsset();
        assertNotNull(retrieved);
        assertEquals("A", retrieved.getName());
        assertEquals(0, assetQueue.getQueueSize()); // It should be removed after retrieval
    }

    @Test
    void testRetrieveAssetWithDependency() {
        Asset a = new Asset("A", 5);
        Asset b = new Asset("B", 3);
        assetQueue.addAsset(a);
        assetQueue.addAsset(b);
        assetQueue.addDependency("A", "B"); // A depends on B
        Asset result = assetQueue.retrieveAsset();
        assertNull(result); // A cannot be retrieved due to unresolved dependency
        assertEquals(2, assetQueue.getQueueSize());
    }

    @Test
    void testRetrieveDependencyAfterResolved() {
        assetQueue.addAsset(new Asset("A", 5));
        assetQueue.addAsset(new Asset("B", 3));
        assetQueue.addDependency("A", "B");

        assetQueue.removeAsset("B"); // Remove B to resolve A’s dependency
        Asset result = assetQueue.retrieveAsset();
        assertEquals("A", result.getName());
    }

    @Test
    void testGetSortedAssets() {
        assetQueue.addAsset(new Asset("B", 5));
        assetQueue.addAsset(new Asset("A", 3));
        assetQueue.addAsset(new Asset("C", 7));
        List<Asset> sorted = assetQueue.getSortedAssets();
        assertEquals(3, sorted.size());
        assertEquals("A", sorted.get(0).getName());
        assertEquals("B", sorted.get(1).getName());
        assertEquals("C", sorted.get(2).getName());
    }

    @Test
    void testGetSortedAssetsEmpty() {
        List<Asset> sorted = assetQueue.getSortedAssets();
        assertTrue(sorted.isEmpty());
    }
}