
package io.github.datastructuresandalgorithm.datastructure.queue;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ArrayQueueTest {

    // --------------------------------------------------
    // Constructor tests
    // --------------------------------------------------

    @Test
    void shouldCreateEmptyQueueUsingDefaultConstructor() {
        ArrayQueue queue = new ArrayQueue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldCreateEmptyQueueWithCustomCapacity() {
        ArrayQueue queue = new ArrayQueue(5);

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldThrowExceptionForNegativeCapacity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ArrayQueue(-1)
        );
    }

    @Test
    void shouldAllowZeroCapacity() {
        ArrayQueue queue = new ArrayQueue(0);

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    // --------------------------------------------------
    // Enqueue tests
    // --------------------------------------------------

    @Test
    void shouldEnqueueSingleElement() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);

        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldEnqueueMultipleElements() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldEnqueueZero() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(0);

        assertEquals(0, queue.peek());
    }

    @Test
    void shouldEnqueueNegativeNumbers() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(-10);
        queue.enqueue(-20);

        assertEquals(-10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    void shouldAllowDuplicateElements() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(10);
        queue.enqueue(10);

        assertEquals(3, queue.size());
        assertEquals(10, queue.dequeue());
        assertEquals(10, queue.dequeue());
        assertEquals(10, queue.dequeue());
    }

    // --------------------------------------------------
    // Dequeue tests
    // --------------------------------------------------

    @Test
    void shouldDequeueSingleElement() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);

        assertEquals(10, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldFollowFifoOrder() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
    }

    @Test
    void shouldThrowExceptionWhenDequeuingEmptyQueue() {
        ArrayQueue queue = new ArrayQueue();

        assertThrows(
                NoSuchElementException.class,
                queue::dequeue
        );
    }

    @Test
    void shouldBecomeEmptyAfterRemovingAllElements() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();
        queue.dequeue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    // --------------------------------------------------
    // Peek tests
    // --------------------------------------------------

    @Test
    void shouldReturnFrontElementWithoutRemovingIt() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldThrowExceptionWhenPeekingEmptyQueue() {
        ArrayQueue queue = new ArrayQueue();

        assertThrows(
                NoSuchElementException.class,
                queue::peek
        );
    }

    @Test
    void shouldReturnNextElementAfterDequeue() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();

        assertEquals(20, queue.peek());
    }

    // --------------------------------------------------
    // Size and empty-state tests
    // --------------------------------------------------

    @Test
    void shouldUpdateSizeAfterEachEnqueue() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        assertEquals(1, queue.size());

        queue.enqueue(20);
        assertEquals(2, queue.size());

        queue.enqueue(30);
        assertEquals(3, queue.size());
    }

    @Test
    void shouldUpdateSizeAfterEachDequeue() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.dequeue();
        assertEquals(2, queue.size());

        queue.dequeue();
        assertEquals(1, queue.size());

        queue.dequeue();
        assertEquals(0, queue.size());
    }

    @Test
    void shouldMaintainEmptyStateAfterRepeatedOperations() {
        ArrayQueue queue = new ArrayQueue();

        queue.enqueue(10);
        queue.dequeue();

        assertTrue(queue.isEmpty());

        queue.enqueue(20);

        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
    }

    // --------------------------------------------------
    // Circular wraparound tests
    // --------------------------------------------------

    @Test
    void shouldReuseFreedArrayPositionsAfterDequeue() {
        ArrayQueue queue = new ArrayQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(10, queue.dequeue());

        queue.enqueue(40);

        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertEquals(40, queue.dequeue());

        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldMaintainFifoOrderAfterMultipleWraparounds() {
        ArrayQueue queue = new ArrayQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(10, queue.dequeue());

        queue.enqueue(40);
        assertEquals(20, queue.dequeue());

        queue.enqueue(50);
        assertEquals(30, queue.dequeue());

        queue.enqueue(60);

        assertEquals(40, queue.dequeue());
        assertEquals(50, queue.dequeue());
        assertEquals(60, queue.dequeue());
    }

    @Test
    void shouldHandleDequeueAndEnqueueRepeatedly() {
        ArrayQueue queue = new ArrayQueue(2);

        for (int i = 0; i < 100; i++) {
            queue.enqueue(i);
            assertEquals(i, queue.dequeue());
        }

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    // --------------------------------------------------
    // Resize tests
    // --------------------------------------------------

    @Test
    void shouldGrowWhenCapacityIsReached() {
        ArrayQueue queue = new ArrayQueue(2);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(3, queue.size());

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
    }

    @Test
    void shouldPreserveFifoOrderAfterGrowing() {
        ArrayQueue queue = new ArrayQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertEquals(40, queue.dequeue());
    }

    @Test
    void shouldGrowCorrectlyWhenQueueIsWrapped() {
        ArrayQueue queue = new ArrayQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.dequeue();
        queue.dequeue();

        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);

        // Queue is full and wrapped.
        // This enqueue must trigger growth.
        queue.enqueue(70);

        assertEquals(5, queue.size());

        assertEquals(30, queue.dequeue());
        assertEquals(40, queue.dequeue());
        assertEquals(50, queue.dequeue());
        assertEquals(60, queue.dequeue());
        assertEquals(70, queue.dequeue());

        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldGrowFromZeroCapacity() {
        ArrayQueue queue = new ArrayQueue(0);

        queue.enqueue(10);

        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());

        queue.enqueue(20);

        assertEquals(2, queue.size());
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
    }

    @Test
    void shouldGrowMultipleTimes() {
        ArrayQueue queue = new ArrayQueue(1);

        for (int i = 1; i <= 100; i++) {
            queue.enqueue(i);
        }

        assertEquals(100, queue.size());

        for (int i = 1; i <= 100; i++) {
            assertEquals(i, queue.dequeue());
        }

        assertTrue(queue.isEmpty());
    }

    @Test
    void shouldPreserveOrderAfterMultipleGrowthOperations() {
        ArrayQueue queue = new ArrayQueue(2);

        for (int i = 1; i <= 50; i++) {
            queue.enqueue(i);
        }

        for (int i = 1; i <= 25; i++) {
            assertEquals(i, queue.dequeue());
        }

        for (int i = 51; i <= 100; i++) {
            queue.enqueue(i);
        }

        for (int i = 26; i <= 100; i++) {
            assertEquals(i, queue.dequeue());
        }

        assertTrue(queue.isEmpty());
    }

    // --------------------------------------------------
    // Large workload test
    // --------------------------------------------------

    @Test
    void shouldHandleLargeNumberOfElements() {
        ArrayQueue queue = new ArrayQueue();

        int numberOfElements = 100_000;

        for (int i = 0; i < numberOfElements; i++) {
            queue.enqueue(i);
        }

        assertEquals(numberOfElements, queue.size());

        for (int i = 0; i < numberOfElements; i++) {
            assertEquals(i, queue.dequeue());
        }

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }
}
