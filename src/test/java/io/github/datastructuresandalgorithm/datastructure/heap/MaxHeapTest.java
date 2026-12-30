package io.github.datastructuresandalgorithm.datastructure.heap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaxHeapTest {
    private void assertMaxHeapProperty(MaxHeap heap) {
        for (int i = 0; i < heap.size(); i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < heap.size()) {
                assertTrue(heap.getElement(i) >= heap.getElement(left));
            }

            if (right < heap.size()) {
                assertTrue(heap.getElement(i) >= heap.getElement(right));
            }
        }
    }
    @Test
    void shouldCreateMaxHeapWithDefaultCapacity() {
        MaxHeap heap = new MaxHeap();

        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());
    }

    @Test
    void shouldCreateMaxHeapWithCustomCapacity() {
        MaxHeap heap = new MaxHeap(20);

        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());
    }

    @Test
    void shouldAllowZeroInitialCapacity() {
        MaxHeap heap = new MaxHeap(0);

        assertTrue(heap.isEmpty());
    }

    @Test
    void shouldThrowExceptionForNegativeCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new MaxHeap(-1));
    }
    @Test
    void shouldInsertSingleElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);

        assertEquals(1, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldInsertElementsInAscendingOrder() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);
        heap.offer(40);
        heap.offer(50);

        assertEquals(5, heap.size());
        assertEquals(50, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldInsertElementsInDescendingOrder() {
        MaxHeap heap = new MaxHeap();

        heap.offer(50);
        heap.offer(40);
        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertEquals(5, heap.size());
        assertEquals(50, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldAllowDuplicateElements() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(10);
        heap.offer(20);
        heap.offer(20);

        assertEquals(4, heap.size());
        assertEquals(20, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldAllowNegativeValues() {
        MaxHeap heap = new MaxHeap();

        heap.offer(-10);
        heap.offer(-20);
        heap.offer(-5);
        heap.offer(-30);

        assertEquals(-5, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldAllowPositiveNegativeAndZeroValues() {
        MaxHeap heap = new MaxHeap();

        heap.offer(0);
        heap.offer(-10);
        heap.offer(20);
        heap.offer(-5);
        heap.offer(15);

        assertEquals(20, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldMaintainMaxHeapPropertyAfterAscendingInsertions() {
        MaxHeap heap = new MaxHeap();

        for (int value = 1; value <= 20; value++) {
            heap.offer(value);
            assertMaxHeapProperty(heap);
        }
    }

    @Test
    void shouldMaintainMaxHeapPropertyAfterDescendingInsertions() {
        MaxHeap heap = new MaxHeap();

        for (int value = 20; value >= 1; value--) {
            heap.offer(value);
            assertMaxHeapProperty(heap);
        }
    }

    @Test
    void shouldMaintainMaxHeapPropertyWithDuplicatesAndNegativeValues() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(-5);
        heap.offer(10);
        heap.offer(-20);
        heap.offer(0);
        heap.offer(-5);

        assertMaxHeapProperty(heap);
    }
    @Test
    void shouldReturnNullWhenPeekingEmptyHeap() {
        MaxHeap heap = new MaxHeap();

        assertNull(heap.peek());
    }

    @Test
    void shouldReturnSingleElementWhenPeeking() {
        MaxHeap heap = new MaxHeap();
        heap.offer(10);

        assertEquals(10, heap.peek());
    }

    @Test
    void shouldReturnMaximumElementWhenPeeking() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(30, heap.peek());
    }

    @Test
    void shouldNotModifyHeapWhenPeeking() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(30, heap.peek());
        assertEquals(3, heap.size());
        assertEquals(30, heap.peek());

        assertMaxHeapProperty(heap);
    }
    @Test
    void shouldReturnNullWhenPollingEmptyHeap() {
        MaxHeap heap = new MaxHeap();

        assertNull(heap.poll());
    }

    @Test
    void shouldRemoveSingleElement() {
        MaxHeap heap = new MaxHeap();
        heap.offer(10);

        assertEquals(10, heap.poll());
        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
    }

    @Test
    void shouldRemoveMaximumElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(30, heap.poll());
        assertEquals(2, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldRemoveElementsInDescendingOrder() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);
        heap.offer(40);
        heap.offer(5);

        assertEquals(40, heap.poll());
        assertEquals(30, heap.poll());
        assertEquals(20, heap.poll());
        assertEquals(10, heap.poll());
        assertEquals(5, heap.poll());

        assertTrue(heap.isEmpty());
    }

    @Test
    void shouldMaintainMaxHeapPropertyAfterPolling() {
        MaxHeap heap = new MaxHeap();

        heap.offer(40);
        heap.offer(20);
        heap.offer(30);
        heap.offer(10);
        heap.offer(50);
        heap.offer(5);

        heap.poll();

        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldRemoveDuplicateValuesCorrectly() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(20);
        heap.offer(5);

        assertEquals(20, heap.poll());
        assertEquals(20, heap.poll());
        assertEquals(10, heap.poll());
        assertEquals(5, heap.poll());
    }
    @Test
    void shouldReturnTrueWhenElementExists() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertTrue(heap.contains(20));
    }

    @Test
    void shouldReturnFalseWhenElementDoesNotExist() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);

        assertFalse(heap.contains(50));
    }

    @Test
    void shouldReturnFalseForEmptyHeap() {
        MaxHeap heap = new MaxHeap();

        assertFalse(heap.contains(10));
    }

    @Test
    void shouldFindNegativeValues() {
        MaxHeap heap = new MaxHeap();

        heap.offer(-10);
        heap.offer(-20);

        assertTrue(heap.contains(-20));
    }

    @Test
    void shouldFindDuplicateValues() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(10);

        assertTrue(heap.contains(10));
    }
    @Test
    void shouldRemoveExistingElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertTrue(heap.remove(20));
        assertFalse(heap.contains(20));
        assertEquals(2, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldReturnFalseWhenRemovingMissingElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(10);
        heap.offer(20);

        assertFalse(heap.remove(50));
        assertEquals(2, heap.size());
    }

    @Test
    void shouldRemoveLastElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertTrue(heap.remove(10));
        assertEquals(2, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldRemoveRootElement() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertTrue(heap.remove(30));
        assertEquals(20, heap.peek());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldRemoveOnlyOneOccurrenceOfDuplicateValue() {
        MaxHeap heap = new MaxHeap();

        heap.offer(20);
        heap.offer(20);
        heap.offer(10);

        assertTrue(heap.remove(20));
        assertEquals(2, heap.size());
        assertTrue(heap.contains(20));
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldReturnFalseWhenRemovingFromEmptyHeap() {
        MaxHeap heap = new MaxHeap();

        assertFalse(heap.remove(10));
        assertEquals(0, heap.size());
    }

    @Test
    void shouldHeapifyUpWhenReplacementIsGreaterThanParent() {
        MaxHeap heap = new MaxHeap();

        heap.offer(50);
        heap.offer(40);
        heap.offer(45);
        heap.offer(20);
        heap.offer(35);
        heap.offer(30);
        heap.offer(25);

        assertTrue(heap.remove(35));

        assertEquals(50, heap.peek());
        assertEquals(6, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldHeapifyDownWhenReplacementIsSmallerThanChild() {
        MaxHeap heap = new MaxHeap();

        heap.offer(50);
        heap.offer(40);
        heap.offer(45);
        heap.offer(20);
        heap.offer(35);
        heap.offer(30);
        heap.offer(10);

        assertTrue(heap.remove(40));

        assertEquals(50, heap.peek());
        assertEquals(6, heap.size());
        assertMaxHeapProperty(heap);
    }
    @Test
    void shouldClearEmptyHeap() {
        MaxHeap heap = new MaxHeap();

        heap.clear();

        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
        assertNull(heap.peek());
        assertNull(heap.poll());
    }

    @Test
    void shouldClearPopulatedHeap() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        heap.clear();

        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
        assertNull(heap.peek());
    }

    @Test
    void shouldAllowInsertionAfterClear() {
        MaxHeap heap = new MaxHeap();

        heap.offer(30);
        heap.offer(10);

        heap.clear();

        heap.offer(20);
        heap.offer(40);

        assertEquals(40, heap.peek());
        assertEquals(2, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldGrowWhenInitialCapacityIsZero() {
        MaxHeap heap = new MaxHeap(0);

        heap.offer(20);
        heap.offer(10);

        assertEquals(20, heap.peek());
        assertEquals(2, heap.size());
        assertMaxHeapProperty(heap);
    }

    @Test
    void shouldGrowWhenCapacityIsExceeded() {
        MaxHeap heap = new MaxHeap(2);

        heap.offer(30);
        heap.offer(20);
        heap.offer(40);

        assertEquals(40, heap.peek());
        assertEquals(3, heap.size());
        assertMaxHeapProperty(heap);
    }

}