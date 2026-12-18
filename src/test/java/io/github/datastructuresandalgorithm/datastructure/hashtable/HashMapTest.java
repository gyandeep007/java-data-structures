package io.github.datastructuresandalgorithm.datastructure.hashtable;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashMapTest {
    @Test
    void shouldCreateHashMapWithGivenCapacity() {
        HashMap map = new HashMap(10);

        assertEquals(0, map.size());
        assertTrue(map.isEmpty());
    }

    @Test
    void shouldCreateHashMapWithZeroCapacity() {
        HashMap map = new HashMap(0);

        assertEquals(0, map.size());
        assertTrue(map.isEmpty());
    }

    @Test
    void shouldThrowExceptionForNegativeCapacity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new HashMap(-1)
        );
    }
    @Test
    void shouldInsertNewKeyValuePair() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");

        assertEquals("Rahul", map.get(101));
        assertEquals(1, map.size());
    }

    @Test
    void shouldInsertMultipleKeyValuePairs() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");
        map.put(102, "Amit");
        map.put(103, "Priya");

        assertEquals("Rahul", map.get(101));
        assertEquals("Amit", map.get(102));
        assertEquals("Priya", map.get(103));
        assertEquals(3, map.size());
    }

    @Test
    void shouldUpdateExistingKeyWithoutIncreasingSize() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");
        map.put(101, "Rahul Sharma");

        assertEquals("Rahul Sharma", map.get(101));
        assertEquals(1, map.size());
    }
    @Test
    void shouldHandleCollisionUsingSeparateChaining() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        assertEquals("Rahul", map.get(105));
        assertEquals("Amit", map.get(115));
        assertEquals("Priya", map.get(125));

        assertEquals(3, map.size());
    }
    @Test
    void shouldUpdateValueInsideCollisionChain() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        map.put(115, "Amit Sharma");

        assertEquals("Amit Sharma", map.get(115));
        assertEquals(3, map.size());
    }
    @Test
    void shouldReturnNullForNonExistingKey() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");

        assertNull(map.get(999));
    }

    @Test
    void shouldHandleNegativeKeys() {
        HashMap map = new HashMap(10);

        map.put(-15, "Rahul");

        assertEquals("Rahul", map.get(-15));
    }

    @Test
    void shouldHandleZeroAsKey() {
        HashMap map = new HashMap(10);

        map.put(0, "Rahul");

        assertEquals("Rahul", map.get(0));
    }
    @Test
    void shouldReturnTrueForExistingKey() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");

        assertTrue(map.containsKey(101));
    }

    @Test
    void shouldReturnFalseForNonExistingKey() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");

        assertFalse(map.containsKey(999));
    }

    @Test
    void shouldFindKeyInsideCollisionChain() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        assertTrue(map.containsKey(115));
    }
    @Test
    void shouldRemoveFirstNodeFromBucket() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        map.remove(125);

        assertFalse(map.containsKey(125));
        assertEquals(2, map.size());
    }

    @Test
    void shouldRemoveMiddleNodeFromCollisionChain() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        map.remove(115);

        assertFalse(map.containsKey(115));
        assertEquals("Rahul", map.get(105));
        assertEquals("Priya", map.get(125));
        assertEquals(2, map.size());
    }

    @Test
    void shouldRemoveLastNodeFromCollisionChain() {
        HashMap map = new HashMap(10);

        map.put(105, "Rahul");
        map.put(115, "Amit");
        map.put(125, "Priya");

        map.remove(105);

        assertFalse(map.containsKey(105));
        assertEquals(2, map.size());
    }

    @Test
    void shouldNotChangeSizeWhenRemovingNonExistingKey() {
        HashMap map = new HashMap(10);

        map.put(101, "Rahul");

        map.remove(999);

        assertEquals(1, map.size());
    }
    @Test
    void shouldReturnCorrectSizeAfterInsertionsAndRemovals() {
        HashMap map = new HashMap(10);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        assertEquals(3, map.size());

        map.remove(2);

        assertEquals(2, map.size());
    }

    @Test
    void shouldReturnEmptyAfterRemovingAllEntries() {
        HashMap map = new HashMap(10);

        map.put(1, "A");
        map.put(2, "B");

        map.remove(1);
        map.remove(2);

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
    @Test
    void shouldResizeWhenLoadFactorExceeded() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        map.put(7, "D");

        assertEquals(4, map.size());

        assertEquals("A", map.get(1));
        assertEquals("B", map.get(2));
        assertEquals("C", map.get(3));
        assertEquals("D", map.get(7));
    }
    @Test
    void shouldRehashEntriesAfterResizing() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        // Inserting this key triggers resizing from 4 to 8.
        map.put(7, "D");

        // Key 7 moves from bucket 3 to bucket 7.
        assertEquals("D", map.get(7));
        assertTrue(map.containsKey(7));
    }
    @Test
    void shouldSupportInsertionWhenInitialCapacityIsZero() {
        HashMap map = new HashMap(0);

        map.put(101, "Rahul");

        assertEquals("Rahul", map.get(101));
        assertEquals(1, map.size());
    }
    @Test
    void shouldNotResizeWhenUpdatingExistingKey() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        map.put(2, "Updated B");

        assertEquals(4, map.capacity());
        assertEquals(3, map.size());
        assertEquals("Updated B", map.get(2));
    }
    @Test
    void shouldNotResizeWhenLoadFactorEqualsThreshold() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        assertEquals(4, map.capacity());
        assertEquals(3, map.size());
    }
    @Test
    void shouldResizeWhenProjectedLoadFactorExceedsThreshold() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(4, "D");

        assertEquals(8, map.capacity());
        assertEquals(4, map.size());
    }
    @Test
    void shouldResizeMultipleTimes() {
        HashMap map = new HashMap(2);

        for (int i = 1; i <= 20; i++) {
            map.put(i, "Value" + i);
        }

        assertEquals(20, map.size());
        assertTrue(map.capacity() >= 27);

        for (int i = 1; i <= 20; i++) {
            assertEquals("Value" + i, map.get(i));
        }
    }
    @Test
    void shouldPreserveCollisionChainsAfterResizing() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(5, "B");
        map.put(9, "C");

        map.put(13, "D");

        assertEquals("A", map.get(1));
        assertEquals("B", map.get(5));
        assertEquals("C", map.get(9));
        assertEquals("D", map.get(13));

        assertEquals(4, map.size());
    }
    @Test
    void shouldHandleNegativeKeysAfterResizing() {
        HashMap map = new HashMap(4);

        map.put(-1, "A");
        map.put(-5, "B");
        map.put(-9, "C");
        map.put(-13, "D");

        assertEquals("A", map.get(-1));
        assertEquals("B", map.get(-5));
        assertEquals("C", map.get(-9));
        assertEquals("D", map.get(-13));
    }
    @Test
    void shouldSupportRemovalAndInsertionAfterResizing() {
        HashMap map = new HashMap(4);

        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(7, "D");

        map.remove(2);
        map.put(10, "E");

        assertFalse(map.containsKey(2));
        assertEquals("A", map.get(1));
        assertEquals("C", map.get(3));
        assertEquals("D", map.get(7));
        assertEquals("E", map.get(10));

        assertEquals(4, map.size());
    }
    @Test
    void shouldHandleRemovalFromEmptyHashMap() {
        HashMap map = new HashMap(10);

        map.remove(100);

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
    @Test
    void shouldNotIncreaseSizeWhenUpdatingSameKeyRepeatedly() {
        HashMap map = new HashMap(4);

        map.put(101, "A");
        map.put(101, "B");
        map.put(101, "C");
        map.put(101, "D");

        assertEquals("D", map.get(101));
        assertEquals(1, map.size());
    }
    @Test
    void shouldReturnNullWhenInsertingNewKey() {
        HashMap map = new HashMap(10);

        assertNull(map.put(10, "A"));
        assertEquals(1, map.size());
    }

    @Test
    void shouldReturnPreviousValueWhenUpdatingExistingKey() {
        HashMap map = new HashMap(10);

        map.put(10, "A");

        assertEquals("A", map.put(10, "B"));
        assertEquals("B", map.get(10));
        assertEquals(1, map.size());
    }

    @Test
    void shouldReturnPreviousNullValueWhenUpdatingNullMapping() {
        HashMap map = new HashMap(10);

        map.put(10, null);

        assertTrue(map.containsKey(10));
        assertNull(map.put(10, "A"));
        assertEquals("A", map.get(10));
        assertEquals(1, map.size());
    }

    @Test
    void shouldReturnPreviousValueWhenRemovingExistingKey() {
        HashMap map = new HashMap(10);

        map.put(10, "A");

        assertEquals("A", map.remove(10));
        assertFalse(map.containsKey(10));
        assertEquals(0, map.size());
    }

    @Test
    void shouldReturnNullWhenRemovingNonExistingKey() {
        HashMap map = new HashMap(10);

        assertNull(map.remove(100));
        assertEquals(0, map.size());
    }
}