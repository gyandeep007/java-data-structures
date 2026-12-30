package io.github.datastructuresandalgorithm.datastructure.heap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinHeapTest {
    @Test
    void shouldInsertSingleElement() {
        MinHeap heap = new MinHeap();

        heap.offer(10);

        assertEquals(1, heap.size());
    }
    @Test
    void shouldInsertElementsInAscendingOrder() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);

        assertEquals(3, heap.size());
    }
    @Test
    void shouldInsertElementsInDescendingOrder() {
        MinHeap heap = new MinHeap();

        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertEquals(3, heap.size());
    }
    @Test
    void shouldAllowDuplicateElements() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(10);
        heap.offer(10);

        assertEquals(3, heap.size());
    }
    @Test
    void shouldAllowNegativeValues() {
        MinHeap heap = new MinHeap();

        heap.offer(-10);
        heap.offer(-20);
        heap.offer(-5);

        assertEquals(3, heap.size());
    }
    private void assertMinHeapProperty(MinHeap heap) {
        for (int i = 0; i < heap.size(); i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < heap.size()) {
                assertTrue(heap.getElement(i) <= heap.getElement(left));
            }

            if (right < heap.size()) {
                assertTrue(heap.getElement(i) <= heap.getElement(right));
            }
        }
    }
    @Test
    void shouldMaintainMinHeapPropertyAfterAscendingInsertions() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);
        heap.offer(40);
        heap.offer(50);

        assertMinHeapProperty(heap);
    }
    @Test
    void shouldMaintainMinHeapPropertyAfterDescendingInsertions() {
        MinHeap heap = new MinHeap();

        heap.offer(50);
        heap.offer(40);
        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertMinHeapProperty(heap);
    }
    @Test
    void shouldMaintainMinHeapPropertyWithDuplicatesAndNegativeValues() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(-5);
        heap.offer(10);
        heap.offer(-20);
        heap.offer(0);
        heap.offer(-5);

        assertMinHeapProperty(heap);
    }
    @Test
    void shouldReturnNullWhenPeekingEmptyHeap() {
        MinHeap heap = new MinHeap();

        assertNull(heap.peek());
    }
    @Test
    void shouldReturnSingleElementWhenPeeking() {
        MinHeap heap = new MinHeap();
        heap.offer(10);

        assertEquals(10, heap.peek());
    }
    @Test
    void shouldReturnMinimumElementWhenPeeking() {
        MinHeap heap = new MinHeap();
        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(10, heap.peek());
    }
    @Test
    void shouldNotModifyHeapWhenPeeking() {
        MinHeap heap = new MinHeap();
        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(10, heap.peek());
        assertEquals(3, heap.size());
        assertEquals(10, heap.peek());

        assertMinHeapProperty(heap);
    }
    @Test
    void shouldReturnNullWhenPollingEmptyHeap() {
        MinHeap heap = new MinHeap();

        assertNull(heap.poll());
    }
    @Test
    void shouldRemoveSingleElement() {
        MinHeap heap = new MinHeap();
        heap.offer(10);

        assertEquals(10, heap.poll());
        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
    }
    @Test
    void shouldRemoveMinimumElement() {
        MinHeap heap = new MinHeap();
        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertEquals(10, heap.poll());
        assertEquals(2, heap.size());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldRemoveElementsInAscendingOrder() {
        MinHeap heap = new MinHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);
        heap.offer(5);

        assertEquals(5, heap.poll());
        assertEquals(10, heap.poll());
        assertEquals(20, heap.poll());
        assertEquals(30, heap.poll());
    }
    @Test
    void shouldMaintainMinHeapPropertyAfterPolling() {
        MinHeap heap = new MinHeap();

        heap.offer(40);
        heap.offer(20);
        heap.offer(30);
        heap.offer(10);
        heap.offer(50);
        heap.offer(5);

        heap.poll();

        assertMinHeapProperty(heap);
    }
    @Test
    void shouldRemoveDuplicateValuesCorrectly() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(5);
        heap.offer(5);
        heap.offer(20);

        assertEquals(5, heap.poll());
        assertEquals(5, heap.poll());
        assertEquals(10, heap.poll());
        assertEquals(20, heap.poll());
    }
    @Test
    void shouldClearEmptyHeap() {
        MinHeap heap = new MinHeap();

        heap.clear();

        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
        assertNull(heap.peek());
        assertNull(heap.poll());
    }
    @Test
    void shouldClearPopulatedHeap() {
        MinHeap heap = new MinHeap();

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
        MinHeap heap = new MinHeap();

        heap.offer(30);
        heap.offer(10);

        heap.clear();
        heap.offer(20);
        heap.offer(5);

        assertEquals(5, heap.peek());
        assertEquals(2, heap.size());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldGrowWhenInitialCapacityIsZero() {
        MinHeap heap = new MinHeap(0);

        heap.offer(20);
        heap.offer(10);

        assertEquals(10, heap.peek());
        assertEquals(2, heap.size());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldGrowWhenCapacityIsExceeded() {
        MinHeap heap = new MinHeap(2);

        heap.offer(30);
        heap.offer(20);
        heap.offer(10);

        assertEquals(10, heap.peek());
        assertEquals(3, heap.size());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldReturnTrueWhenElementExists() {
        MinHeap heap = new MinHeap();

        heap.offer(30);
        heap.offer(10);
        heap.offer(20);

        assertTrue(heap.contains(20));
    }
    @Test
    void shouldReturnFalseWhenElementDoesNotExist() {
        MinHeap heap = new MinHeap();

        heap.offer(30);
        heap.offer(10);

        assertFalse(heap.contains(50));
    }
    @Test
    void shouldReturnFalseForEmptyHeap() {
        MinHeap heap = new MinHeap();

        assertFalse(heap.contains(10));
    }
    @Test
    void shouldFindNegativeValues() {
        MinHeap heap = new MinHeap();

        heap.offer(-10);
        heap.offer(-20);

        assertTrue(heap.contains(-20));
    }
    @Test
    void shouldFindDuplicateValues() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(10);

        assertTrue(heap.contains(10));
    }
    @Test
    void shouldRemoveExistingElement() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);

        assertTrue(heap.remove(20));
        assertFalse(heap.contains(20));
        assertEquals(2, heap.size());
    }
    @Test
    void shouldReturnFalseWhenRemovingMissingElement() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);

        assertFalse(heap.remove(50));
        assertEquals(2, heap.size());
    }
    @Test
    void shouldRemoveLastElement() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);

        assertTrue(heap.remove(30));
        assertEquals(2, heap.size());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldRemoveRootElement() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(20);
        heap.offer(30);

        assertTrue(heap.remove(10));
        assertEquals(20, heap.peek());
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldRemoveOnlyOneOccurrenceOfDuplicateValue() {
        MinHeap heap = new MinHeap();

        heap.offer(10);
        heap.offer(10);
        heap.offer(20);

        assertTrue(heap.remove(10));
        assertEquals(2, heap.size());
        assertTrue(heap.contains(10));
        assertMinHeapProperty(heap);
    }
    @Test
    void shouldReturnFalseWhenRemovingFromEmptyHeap() {
        MinHeap heap = new MinHeap();

        assertFalse(heap.remove(10));
        assertEquals(0, heap.size());
    }
    @Test
    void shouldHeapifyUpWhenReplacementIsSmallerThanParent() {
        MinHeap heap = new MinHeap();

        heap.offer(5);
        heap.offer(10);
        heap.offer(8);
        heap.offer(20);
        heap.offer(15);
        heap.offer(12);
        heap.offer(9);

        assertTrue(heap.remove(15));

        assertEquals(5, heap.peek());
        assertMinHeapProperty(heap);
        assertEquals(6, heap.size());
    }
    @Test
    void shouldHeapifyDownWhenReplacementIsGreaterThanChild() {
        MinHeap heap = new MinHeap();

        heap.offer(5);
        heap.offer(10);
        heap.offer(8);
        heap.offer(20);
        heap.offer(15);
        heap.offer(12);
        heap.offer(30);

        assertTrue(heap.remove(10));

        assertEquals(5, heap.peek());
        assertMinHeapProperty(heap);
        assertEquals(6, heap.size());
    }
}