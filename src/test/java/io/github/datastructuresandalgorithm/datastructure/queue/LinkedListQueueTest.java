
package io.github.datastructuresandalgorithm.datastructure.queue;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListQueueTest {

    // Constructor and initial state

    @Test
    void shouldCreateEmptyQueue() {
        LinkedListQueue queue = new LinkedListQueue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    // Enqueue tests

    @Test
    void shouldEnqueueSingleElement() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);

        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldEnqueueMultipleElements() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldEnqueueZero() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(0);

        assertEquals(0, queue.peek());
    }

    @Test
    void shouldEnqueueNegativeValues() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(-10);
        queue.enqueue(-20);

        assertEquals(-10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    void shouldAllowDuplicateElements() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(10);
        queue.enqueue(10);

        assertEquals(3, queue.size());
        assertEquals(10, queue.dequeue());
        assertEquals(10, queue.dequeue());
        assertEquals(10, queue.dequeue());
    }

    // Dequeue tests

    @Test
    void shouldDequeueSingleElement() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);

        assertEquals(10, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldFollowFifoOrder() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
    }

    @Test
    void shouldThrowExceptionWhenDequeuingEmptyQueue() {
        LinkedListQueue queue = new LinkedListQueue();

        assertThrows(
                NoSuchElementException.class,
                queue::dequeue
        );
    }

    @Test
    void shouldBecomeEmptyAfterRemovingAllElements() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();
        queue.dequeue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void shouldAllowEnqueueAfterQueueBecomesEmpty() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.dequeue();

        queue.enqueue(20);

        assertEquals(1, queue.size());
        assertEquals(20, queue.peek());
        assertEquals(20, queue.dequeue());
    }

    // Peek tests

    @Test
    void shouldReturnFrontWithoutRemovingElement() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void shouldThrowExceptionWhenPeekingEmptyQueue() {
        LinkedListQueue queue = new LinkedListQueue();

        assertThrows(
                NoSuchElementException.class,
                queue::peek
        );
    }

    @Test
    void shouldReturnNextElementAfterDequeue() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();

        assertEquals(20, queue.peek());
    }

    // Size and empty-state tests

    @Test
    void shouldUpdateSizeAfterEachEnqueue() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        assertEquals(1, queue.size());

        queue.enqueue(20);
        assertEquals(2, queue.size());

        queue.enqueue(30);
        assertEquals(3, queue.size());
    }

    @Test
    void shouldUpdateSizeAfterEachDequeue() {
        LinkedListQueue queue = new LinkedListQueue();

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
    void shouldHandleRepeatedEnqueueAndDequeue() {
        LinkedListQueue queue = new LinkedListQueue();

        for (int i = 0; i < 100; i++) {
            queue.enqueue(i);
            assertEquals(i, queue.dequeue());
        }

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    // Alternating operation tests

    @Test
    void shouldMaintainFifoOrderDuringAlternatingOperations() {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.dequeue());

        queue.enqueue(30);
        queue.enqueue(40);

        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());

        queue.enqueue(50);

        assertEquals(40, queue.dequeue());
        assertEquals(50, queue.dequeue());

        assertTrue(queue.isEmpty());
    }

    // Large workload test

    @Test
    void shouldHandleLargeNumberOfElements() {
        LinkedListQueue queue = new LinkedListQueue();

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
