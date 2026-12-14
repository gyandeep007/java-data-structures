package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CircularSinglyLinkedListTest {
    @Test
    void shouldCreateEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldReturnZeroSizeForEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertEquals(0, list.size());
        assertEquals(0, list.size());
    }

    @Test
    void shouldReturnEmptyForNewList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertTrue(list.isEmpty());
        assertTrue(list.isEmpty());
    }
    @Test
    void shouldAddFirstElementToEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(10);

        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }

    @Test
    void shouldAddMultipleElementsAtBeginning() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(10);
        list.addFirst(20);
        list.addFirst(30);

        assertEquals(3, list.size());
    }
    @Test
    void shouldReturnFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(10);

        assertEquals(10, list.getFirst());
    }

    @Test
    void shouldReturnLatestAddedFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(10);
        list.addFirst(20);
        list.addFirst(30);

        assertEquals(30, list.getFirst());
    }

    @Test
    void shouldThrowExceptionWhenGettingFirstFromEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(NoSuchElementException.class, list::getFirst);
    }
    @Test
    void shouldAddLastElementToEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addLast(10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
    }

    @Test
    void shouldAddMultipleElementsAtEnd() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(3, list.size());
        assertEquals(10, list.getFirst());
    }

    @Test
    void shouldSupportMixedAddFirstAndAddLast() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);

        assertEquals(4, list.size());
        assertEquals(10, list.getFirst());
    }
    @Test
    void shouldReturnLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addLast(10);

        assertEquals(10, list.getLast());
    }

    @Test
    void shouldReturnLatestAddedLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.getLast());
    }

    @Test
    void shouldThrowExceptionWhenGettingLastFromEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(NoSuchElementException.class, list::getLast);
    }

    @Test
    void shouldPrintNothingWhenListIsEmpty() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            list.printList();

            assertEquals("", output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void shouldPrintSingleElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addFirst(10);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            list.printList();

            assertEquals("10", output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void shouldPrintMultipleElements() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            list.printList();

            assertEquals("10-->20-->30", output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void shouldPrintElementsInCorrectOrderAfterMixedInsertion() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.addFirst(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            list.printList();

            assertEquals("10-->20-->30-->40", output.toString(StandardCharsets.UTF_8));
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void shouldGetFirstElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(10, list.get(0));
    }

    @Test
    void shouldGetMiddleElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(20, list.get(1));
    }

    @Test
    void shouldGetLastElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.get(2));
    }

    @Test
    void shouldThrowExceptionForNegativeIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void shouldThrowExceptionForIndexEqualToSize() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(2));
    }

    @Test
    void shouldThrowExceptionWhenGettingFromEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    @Test
    void shouldInsertAtBeginning() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(20);
        list.addLast(30);

        list.insert(0, 10);

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void shouldInsertAtEnd() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.insert(2, 30);

        assertEquals(3, list.size());
        assertEquals(30, list.getLast());
    }

    @Test
    void shouldInsertInMiddle() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.insert(1, 15);

        assertEquals(4, list.size());
        assertEquals(15, list.get(1));
    }

    @Test
    void shouldInsertIntoEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.insert(0, 10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void shouldThrowExceptionForNegativeInsertIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.insert(-1, 10));
    }

    @Test
    void shouldThrowExceptionForIndexGreaterThanSize() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.insert(2, 20));
    }

    @Test
    void shouldUpdateFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.set(0, 15);

        assertEquals(15, list.get(0));
    }

    @Test
    void shouldUpdateMiddleElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.set(1, 25);

        assertEquals(25, list.get(1));
    }

    @Test
    void shouldUpdateLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.set(2, 35);

        assertEquals(35, list.getLast());
    }

    @Test
    void shouldNotChangeSizeAfterSet() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.set(0, 15);

        assertEquals(2, list.size());
    }

    @Test
    void shouldThrowExceptionForNegativeSetIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(-1, 20));
    }

    @Test
    void shouldThrowExceptionForSetIndexEqualToSize() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.set(1, 20));
    }

    @Test
    void shouldRemoveFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        int removed = list.removeFirst();

        assertEquals(10, removed);
        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
    }

    @Test
    void shouldRemoveOnlyElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addFirst(10);

        int removed = list.removeFirst();

        assertEquals(10, removed);
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void shouldRemoveFirstElementAfterMultipleInsertions() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addFirst(20);
        list.addFirst(10);
        list.addLast(30);

        assertEquals(10, list.removeFirst());
        assertEquals(20, list.getFirst());
    }

    @Test
    void shouldRestoreSingleNodeStateAfterRemovingFromTwoNodeList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(10, list.removeFirst());

        assertEquals(1, list.size());
        assertEquals(20, list.getFirst());
        assertEquals(20, list.getLast());
    }

    @Test
    void shouldThrowExceptionWhenRemovingFromEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void shouldRemainEmptyAfterRemovingOnlyElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        list.removeFirst();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldRemoveLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.removeLast());

        assertEquals(2, list.size());
        assertEquals(20, list.getLast());
    }



    @Test
    void shouldRemoveLastElementFromTwoNodeList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(20, list.removeLast());

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void shouldPreserveFirstElementAfterRemovingLast() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.removeLast();

        assertEquals(10, list.getFirst());
    }

    @Test
    void shouldThrowExceptionWhenRemovingLastFromEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertThrows(NoSuchElementException.class, list::removeLast);
    }

    @Test
    void shouldAllowInsertionAfterRemovingLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.removeLast();
        list.addLast(30);

        assertEquals(2, list.size());
        assertEquals(30, list.getLast());
    }


    @Test
    void shouldRemoveFirstElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(10, list.remove(0));

        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
    }

    @Test
    void shouldRemoveLastElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.remove(2));

        assertEquals(2, list.size());
        assertEquals(20, list.getLast());
    }

    @Test
    void shouldRemoveMiddleElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        assertEquals(20, list.remove(1));

        assertEquals(3, list.size());
        assertEquals(30, list.get(1));
    }

    @Test
    void shouldRemoveOnlyElementByIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addFirst(10);

        assertEquals(10, list.remove(0));

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldThrowExceptionForNegativeRemoveIndex() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(-1));
    }


    @Test
    void shouldFindFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(0, list.search(10));
    }

    @Test
    void shouldFindMiddleElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(1, list.search(20));
    }

    @Test
    void shouldFindLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(2, list.search(30));
    }

    @Test
    void shouldReturnMinusOneWhenElementNotFound() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(-1, list.search(50));
    }

    @Test
    void shouldReturnMinusOneWhenSearchingEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertEquals(-1, list.search(10));
    }

    @Test
    void shouldReturnFirstOccurrenceForDuplicateElements() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(10);
        list.addLast(30);

        assertEquals(0, list.search(10));
    }

    @Test
    void shouldReturnTrueWhenElementExists() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertTrue(list.contains(20));
    }

    @Test
    void shouldReturnFalseWhenElementDoesNotExist() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertFalse(list.contains(50));
    }

    @Test
    void shouldReturnFalseWhenListIsEmpty() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        assertFalse(list.contains(10));
    }

    @Test
    void shouldReturnTrueForFirstElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertTrue(list.contains(10));
    }

    @Test
    void shouldReturnTrueForLastElement() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertTrue(list.contains(20));
    }

    @Test
    void shouldClearEmptyList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldClearSingleNodeList() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addFirst(10);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void shouldClearMultipleNodes() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals(-1, list.search(20));
    }

    @Test
    void shouldAllowAddingElementsAfterClear() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.clear();
        list.addFirst(30);
        list.addLast(40);

        assertEquals(2, list.size());
        assertEquals(30, list.getFirst());
        assertEquals(40, list.getLast());
    }


    @Test
    void shouldPreserveFirstAndLastAfterMiddleRemoval() {
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        list.remove(1);

        assertEquals(10, list.getFirst());
        assertEquals(40, list.getLast());
        assertEquals(3, list.size());
    }



}