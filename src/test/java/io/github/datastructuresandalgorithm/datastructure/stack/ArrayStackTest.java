package io.github.datastructuresandalgorithm.datastructure.stack;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ArrayStackTest {



        @Test
        void shouldCreateEmptyStackWithDefaultCapacity() {
            Stack stack = new ArrayStack();

            assertTrue(stack.isEmpty());
            assertEquals(0, stack.size());
        }

        @Test
        void shouldCreateEmptyStackWithCustomCapacity() {
            Stack stack = new ArrayStack(5);

            assertTrue(stack.isEmpty());
            assertEquals(0, stack.size());
        }

        @Test
        void shouldPushElement() {
            Stack stack = new ArrayStack();

            stack.push(10);

            assertFalse(stack.isEmpty());
            assertEquals(1, stack.size());
            assertEquals(10, stack.peek());
        }

        @Test
        void shouldPopElementInLifoOrder() {
            Stack stack = new ArrayStack();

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
            Stack stack = new ArrayStack();

            stack.push(10);
            stack.push(20);

            assertEquals(20, stack.peek());
            assertEquals(2, stack.size());
            assertEquals(20, stack.peek());
        }

        @Test
        void shouldThrowExceptionWhenPoppingEmptyStack() {
            Stack stack = new ArrayStack();

            assertThrows(NoSuchElementException.class, stack::pop);
        }

        @Test
        void shouldThrowExceptionWhenPeekingEmptyStack() {
            Stack stack = new ArrayStack();

            assertThrows(NoSuchElementException.class, stack::peek);
        }

        @Test
        void shouldMaintainCorrectSizeAfterMultipleOperations() {
            Stack stack = new ArrayStack(2);

            stack.push(10);
            stack.push(20);
            assertEquals(2, stack.size());

            stack.push(30);
            assertEquals(3, stack.size());

            stack.pop();
            assertEquals(2, stack.size());

            stack.pop();
            assertEquals(1, stack.size());
        }
    @Test
    void shouldResizeWhenStackExceedsInitialCapacity() {
        Stack stack = new ArrayStack(2);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        assertEquals(5, stack.size());
        assertEquals(50, stack.pop());
        assertEquals(40, stack.pop());
        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }
    @Test
    void shouldSupportDuplicateValues() {
        Stack stack = new ArrayStack();

        stack.push(10);
        stack.push(20);
        stack.push(10);

        assertEquals(10, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }
    @Test
    void shouldSupportNegativeValues() {
        Stack stack = new ArrayStack();

        stack.push(-10);
        stack.push(-20);

        assertEquals(-20, stack.pop());
        assertEquals(-10, stack.pop());
    }
    @Test
    void shouldSupportZeroInitialCapacity() {
        Stack stack = new ArrayStack(0);

        assertTrue(stack.isEmpty());

        stack.push(10);

        assertEquals(10, stack.peek());
        assertEquals(1, stack.size());
    }
    @Test
    void shouldRejectNegativeInitialCapacity() {
        assertThrows(
                NegativeArraySizeException.class,
                () -> new ArrayStack(-1)
        );
    }


}