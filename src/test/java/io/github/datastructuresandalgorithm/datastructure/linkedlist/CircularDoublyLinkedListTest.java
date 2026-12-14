package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CircularDoublyLinkedListTest {
    @Test
    void addFirstToEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.addFirst(10);

        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void addFirstToNonEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.addFirst(20);
        list.addFirst(10);

        assertEquals(2, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(20, list.getLast());
    }

    @Test
    void addFirstMultipleElements() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.addFirst(30);
        list.addFirst(20);
        list.addFirst(10);

        assertEquals(3, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(30, list.getLast());
    }
    @Test
    void insertIntoEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.insert(0, 10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void insertAtBeginning() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(20);
        list.addLast(30);

        list.insert(0, 10);

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
    }

    @Test
    void insertAtMiddle() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.insert(1, 99);

        assertEquals(4, list.size());
        assertEquals(10, list.get(0));
        assertEquals(99, list.get(1));
        assertEquals(20, list.get(2));
        assertEquals(30, list.get(3));
    }

    @Test
    void insertAtEnd() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.insert(2, 30);

        assertEquals(3, list.size());
        assertEquals(30, list.getLast());
    }

    @Test
    void insertWithInvalidIndex() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> list.insert(1, 10)
        );
    }
    @Test
    void removeFirstFromEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void removeFirstFromSingleNodeList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addFirst(10);

        assertEquals(10, list.removeFirst());

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void removeFirstFromMultipleNodes() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(10, list.removeFirst());

        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
        assertEquals(30, list.getLast());
    }
    @Test
    void removeLastFromEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    void removeLastFromSingleNodeList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);

        assertEquals(10, list.removeLast());

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void removeLastFromMultipleNodes() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.removeLast());

        assertEquals(2, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(20, list.getLast());
    }
    @Test
    void removeFromBeginning() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(10, list.remove(0));
        assertEquals(20, list.getFirst());
        assertEquals(2, list.size());
    }

    @Test
    void removeFromMiddle() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        assertEquals(30, list.remove(2));

        assertEquals(3, list.size());
        assertEquals(20, list.get(1));
        assertEquals(40, list.getLast());
    }

    @Test
    void removeFromEnd() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.remove(2));
        assertEquals(20, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void removeWithInvalidIndex() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
    }
    @Test
    void searchExistingElement() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(2, list.search(30));
    }

    @Test
    void searchNonExistingElement() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(-1, list.search(99));
    }

    @Test
    void searchInEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        assertEquals(-1, list.search(10));
    }

    @Test
    void containsExistingElement() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertTrue(list.contains(20));
    }

    @Test
    void containsNonExistingElement() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);

        assertFalse(list.contains(99));
    }

    @Test
    void clearList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertThrows(NoSuchElementException.class, list::getFirst);
        assertThrows(NoSuchElementException.class, list::getLast);
    }

    @Test
    void clearEmptyList() {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }
    private void assertCircularInvariants(CircularDoublyLinkedList list)
            throws Exception {

        Field headField =
                CircularDoublyLinkedList.class.getDeclaredField("head");
        Field tailField =
                CircularDoublyLinkedList.class.getDeclaredField("tail");
        Field countField =
                CircularDoublyLinkedList.class.getDeclaredField("count");

        headField.setAccessible(true);
        tailField.setAccessible(true);
        countField.setAccessible(true);

        Object head = headField.get(list);
        Object tail = tailField.get(list);
        int count = countField.getInt(list);

        if (count == 0) {
            assertNull(head);
            assertNull(tail);
            return;
        }

        assertNotNull(head);
        assertNotNull(tail);

        Class<?> nodeClass = head.getClass();

        Field nextField = nodeClass.getDeclaredField("next");
        Field prevField = nodeClass.getDeclaredField("prev");

        nextField.setAccessible(true);
        prevField.setAccessible(true);

        assertSame(tail, prevField.get(head));
        assertSame(head, nextField.get(tail));

        Object current = head;

        for (int i = 0; i < count; i++) {
            Object next = nextField.get(current);
            Object previous = prevField.get(current);

            assertSame(current, prevField.get(next));
            assertSame(current, nextField.get(previous));

            current = next;
        }

        assertSame(head, current);
    }
}