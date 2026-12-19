
package io.github.datastructuresandalgorithm.datastructure.hashtable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashSetTest {

    private HashSet set;

    @BeforeEach
    void setUp() {
        set = new HashSet();
    }

    // Constructor and initial state

    @Test
    void newHashSetShouldBeEmpty() {
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    // Add operations

    @Test
    void addShouldReturnTrueForNewElement() {
        assertTrue(set.add(10));
    }

    @Test
    void addShouldReturnFalseForDuplicateElement() {
        assertTrue(set.add(10));
        assertFalse(set.add(10));
    }

    @Test
    void addShouldNotIncreaseSizeForDuplicateElement() {
        set.add(10);
        set.add(10);

        assertEquals(1, set.size());
    }

    @Test
    void addShouldSupportMultipleUniqueElements() {
        assertTrue(set.add(10));
        assertTrue(set.add(20));
        assertTrue(set.add(30));

        assertEquals(3, set.size());
    }

    @Test
    void addShouldSupportNegativeValues() {
        assertTrue(set.add(-10));
        assertTrue(set.add(-20));

        assertEquals(2, set.size());
    }

    @Test
    void addShouldSupportZero() {
        assertTrue(set.add(0));
        assertTrue(set.contains(0));
        assertEquals(1, set.size());
    }

    @Test
    void addShouldSupportIntegerMinimumValue() {
        assertTrue(set.add(Integer.MIN_VALUE));
        assertTrue(set.contains(Integer.MIN_VALUE));
    }

    @Test
    void addShouldSupportIntegerMaximumValue() {
        assertTrue(set.add(Integer.MAX_VALUE));
        assertTrue(set.contains(Integer.MAX_VALUE));
    }

    @Test
    void addShouldSupportDuplicateNegativeValues() {
        assertTrue(set.add(-10));
        assertFalse(set.add(-10));

        assertEquals(1, set.size());
    }

    // Contains operations

    @Test
    void containsShouldReturnTrueForExistingElement() {
        set.add(10);

        assertTrue(set.contains(10));
    }

    @Test
    void containsShouldReturnFalseForMissingElement() {
        assertFalse(set.contains(10));
    }

    @Test
    void containsShouldReturnFalseAfterRemovingElement() {
        set.add(10);
        set.remove(10);

        assertFalse(set.contains(10));
    }

    @Test
    void containsShouldWorkAfterMultipleInsertions() {
        set.add(10);
        set.add(20);
        set.add(30);

        assertTrue(set.contains(10));
        assertTrue(set.contains(20));
        assertTrue(set.contains(30));
        assertFalse(set.contains(40));
    }

    // Remove operations

    @Test
    void removeShouldReturnTrueForExistingElement() {
        set.add(10);

        assertTrue(set.remove(10));
    }

    @Test
    void removeShouldReturnFalseForMissingElement() {
        assertFalse(set.remove(10));
    }

    @Test
    void removeShouldDecreaseSize() {
        set.add(10);
        set.add(20);

        assertTrue(set.remove(10));

        assertEquals(1, set.size());
    }

    @Test
    void removeShouldMakeSetEmptyWhenLastElementIsRemoved() {
        set.add(10);

        assertTrue(set.remove(10));

        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    void removeShouldNotChangeSizeForMissingElement() {
        set.add(10);

        assertFalse(set.remove(20));

        assertEquals(1, set.size());
    }

    @Test
    void removeShouldSupportNegativeValues() {
        set.add(-10);

        assertTrue(set.remove(-10));
        assertFalse(set.contains(-10));
    }

    @Test
    void removeShouldSupportZero() {
        set.add(0);

        assertTrue(set.remove(0));
        assertFalse(set.contains(0));
    }

    @Test
    void removeShouldReturnFalseWhenCalledTwice() {
        set.add(10);

        assertTrue(set.remove(10));
        assertFalse(set.remove(10));
    }

    // Size and empty state

    @Test
    void sizeShouldCountOnlyUniqueElements() {
        set.add(10);
        set.add(20);
        set.add(10);
        set.add(30);
        set.add(20);

        assertEquals(3, set.size());
    }

    @Test
    void isEmptyShouldReturnFalseAfterAddingElement() {
        set.add(10);

        assertFalse(set.isEmpty());
    }

    @Test
    void isEmptyShouldReturnTrueAfterRemovingAllElements() {
        set.add(10);
        set.add(20);

        set.remove(10);
        set.remove(20);

        assertTrue(set.isEmpty());
    }

    // Clear operations

    @Test
    void clearShouldRemoveAllElements() {
        set.add(10);
        set.add(20);
        set.add(30);

        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    void clearShouldWorkOnEmptySet() {
        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    void clearShouldAllowAddingElementsAgain() {
        set.add(10);
        set.add(20);

        set.clear();

        assertTrue(set.add(30));
        assertTrue(set.contains(30));
        assertEquals(1, set.size());
    }

    // Collision handling

    @Test
    void shouldHandleElementsWithSameBucketIndex() {
        // Initial capacity is zero.
        // After resizing, these values may map to the same bucket.
        set.add(1);
        set.add(3);
        set.add(5);
        set.add(7);

        assertEquals(4, set.size());

        assertTrue(set.contains(1));
        assertTrue(set.contains(3));
        assertTrue(set.contains(5));
        assertTrue(set.contains(7));
    }

    @Test
    void shouldRemoveElementFromCollisionChain() {
        set.add(1);
        set.add(3);
        set.add(5);

        assertTrue(set.remove(3));

        assertTrue(set.contains(1));
        assertFalse(set.contains(3));
        assertTrue(set.contains(5));

        assertEquals(2, set.size());
    }

    @Test
    void shouldRemoveHeadElementFromCollisionChain() {
        set.add(1);
        set.add(3);
        set.add(5);

        assertTrue(set.remove(5));

        assertTrue(set.contains(1));
        assertTrue(set.contains(3));
        assertEquals(2, set.size());
    }

    @Test
    void shouldRemoveLastElementFromCollisionChain() {
        set.add(1);
        set.add(3);
        set.add(5);

        assertTrue(set.remove(1));

        assertTrue(set.contains(3));
        assertTrue(set.contains(5));
        assertEquals(2, set.size());
    }

    // Resizing

    @Test
    void shouldSupportResizingWithManyElements() {
        for (int i = 0; i < 1000; i++) {
            assertTrue(set.add(i));
        }

        assertEquals(1000, set.size());

        for (int i = 0; i < 1000; i++) {
            assertTrue(set.contains(i));
        }
    }

    @Test
    void shouldNotIncreaseSizeWhenAddingDuplicatesAfterResizing() {
        for (int i = 0; i < 100; i++) {
            set.add(i);
        }

        for (int i = 0; i < 100; i++) {
            assertFalse(set.add(i));
        }

        assertEquals(100, set.size());
    }

    @Test
    void shouldSupportRemovalAfterResizing() {
        for (int i = 0; i < 100; i++) {
            set.add(i);
        }

        for (int i = 0; i < 50; i++) {
            assertTrue(set.remove(i));
        }

        assertEquals(50, set.size());

        for (int i = 50; i < 100; i++) {
            assertTrue(set.contains(i));
        }
    }

    @Test
    void shouldSupportAddingAfterClearFollowingResizing() {
        for (int i = 0; i < 100; i++) {
            set.add(i);
        }

        set.clear();

        for (int i = 100; i < 200; i++) {
            assertTrue(set.add(i));
        }

        assertEquals(100, set.size());
    }

    // Repeated operations

    @Test
    void shouldSupportRepeatedAddAndRemoveOperations() {
        assertTrue(set.add(10));
        assertTrue(set.remove(10));

        assertTrue(set.add(10));
        assertTrue(set.contains(10));

        assertEquals(1, set.size());
    }

    @Test
    void shouldRemainConsistentAfterMixedOperations() {
        set.add(10);
        set.add(20);
        set.add(30);

        set.remove(20);
        set.add(40);
        set.add(10);

        assertEquals(3, set.size());
        assertTrue(set.contains(10));
        assertFalse(set.contains(20));
        assertTrue(set.contains(30));
        assertTrue(set.contains(40));
    }
}
