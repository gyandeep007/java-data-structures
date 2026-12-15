package io.github.datastructuresandalgorithm.datastructure.stack;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListStackTest {



        @Test
        void shouldCreateEmptyStack() {
            Stack stack = new LinkedListStack();

            assertTrue(stack.isEmpty());
            assertEquals(0, stack.size());
        }

        @Test
        void shouldPushElement() {
            Stack stack = new LinkedListStack();

            stack.push(10);

            assertFalse(stack.isEmpty());
            assertEquals(1, stack.size());
            assertEquals(10, stack.peek());
        }

        @Test
        void shouldPopElementInLifoOrder() {
            Stack stack = new LinkedListStack();

            stack.push(10);
            stack.push(20);
            stack.push(30);

            assertEquals(30, stack.pop());
            assertEquals(20, stack.pop());
            assertEquals(10, stack.pop());

            assertTrue(stack.isEmpty());
        }

        @Test
        void shouldPeekWithoutRemovingElement() {
            Stack stack = new LinkedListStack();

            stack.push(10);
            stack.push(20);

            assertEquals(20, stack.peek());
            assertEquals(2, stack.size());
            assertEquals(20, stack.peek());
        }

        @Test
        void shouldThrowExceptionWhenPoppingEmptyStack() {
            Stack stack = new LinkedListStack();

            assertThrows(NoSuchElementException.class, stack::pop);
        }

        @Test
        void shouldThrowExceptionWhenPeekingEmptyStack() {
            Stack stack = new LinkedListStack();

            assertThrows(NoSuchElementException.class, stack::peek);
        }

        @Test
        void shouldSupportDuplicateValues() {
            Stack stack = new LinkedListStack();

            stack.push(10);
            stack.push(20);
            stack.push(10);

            assertEquals(10, stack.pop());
            assertEquals(20, stack.pop());
            assertEquals(10, stack.pop());
        }

        @Test
        void shouldSupportNegativeValues() {
            Stack stack = new LinkedListStack();

            stack.push(-10);
            stack.push(-20);

            assertEquals(-20, stack.pop());
            assertEquals(-10, stack.pop());
        }
    @Test
    void shouldBecomeEmptyAfterPoppingLastElement() {
        Stack stack = new LinkedListStack();

        stack.push(10);

        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }
    @Test
    void shouldSupportRepeatedPushAndPopOperations() {
        Stack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());

        stack.push(30);
        stack.push(40);

        assertEquals(40, stack.pop());
        assertEquals(30, stack.pop());
        assertEquals(10, stack.pop());

        assertTrue(stack.isEmpty());
    }
    @Test
    void shouldSupportLargeNumberOfElements() {
        Stack stack = new LinkedListStack();

        for (int i = 1; i <= 10000; i++) {
            stack.push(i);
        }

        assertEquals(10000, stack.size());

        for (int i = 10000; i >= 1; i--) {
            assertEquals(i, stack.pop());
        }

        assertTrue(stack.isEmpty());
    }
    @Test
    void shouldSupportZeroValue() {
        Stack stack = new LinkedListStack();

        stack.push(0);

        assertEquals(0, stack.peek());
        assertEquals(0, stack.pop());
        assertTrue(stack.isEmpty());
    }
    @Test
    void shouldMaintainCorrectSizeAfterEveryOperation() {
        Stack stack = new LinkedListStack();

        assertEquals(0, stack.size());

        stack.push(10);
        assertEquals(1, stack.size());

        stack.push(20);
        assertEquals(2, stack.size());

        stack.pop();
        assertEquals(1, stack.size());

        stack.pop();
        assertEquals(0, stack.size());

        assertTrue(stack.isEmpty());
    }

}