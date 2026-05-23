import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssetQueueTest {

    @Test
    public void testAddAsset() {

        AssetQueue queue = new AssetQueue();

        queue.addAsset(new Asset("Laptop", 5));

        assertEquals(1, queue.getQueueSize());
    }

    @Test
    public void testRemoveAsset() {

        AssetQueue queue = new AssetQueue();

        queue.addAsset(new Asset("Mouse", 10));

        queue.removeAsset("Mouse");

        assertEquals(0, queue.getQueueSize());
    }

    @Test
    public void testRetrieveAsset() {

        AssetQueue queue = new AssetQueue();

        Asset asset = new Asset("Keyboard", 3);

        queue.addAsset(asset);

        Asset retrieved = queue.retrieveAsset();

        assertEquals(asset, retrieved);
    }

    @Test
    public void testPriorityQueue() {

        AssetQueue queue = new AssetQueue();

        queue.addAsset(new Asset("A", 2));
        queue.addAsset(new Asset("B", 10));

        assertEquals("B",
                queue.getPriorityQueue().peek().getName());
    }

    @Test
    public void testSortedAssets() {

        AssetQueue queue = new AssetQueue();

        queue.addAsset(new Asset("Zebra", 1));
        queue.addAsset(new Asset("Apple", 5));

        assertEquals("Apple",
                queue.getSortedAssets().get(0).getName());
    }

    @Test
    public void testDependencies() {

        AssetQueue queue = new AssetQueue();

        queue.addAsset(new Asset("Computer", 1));
        queue.addAsset(new Asset("Monitor", 1));

        queue.addDependency("Computer", "Monitor");

        assertFalse(queue.canRetrieveAsset("Computer"));

        queue.removeAsset("Monitor");

        assertTrue(queue.canRetrieveAsset("Computer"));
    }
}