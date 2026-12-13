package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedListTest {
    @Test
    void addFirstToEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(10);

        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }

    @Test
    void addFirstToNonEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(20);
        list.addFirst(10);

        assertEquals(2, list.size());
    }

    @Test
    void addFirstMultipleTimes() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(30);
        list.addFirst(20);
        list.addFirst(10);

        assertEquals(3, list.size());
    }

    @Test
    void addFirstDuplicateValues() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(10);
        list.addFirst(10);
        list.addFirst(10);

        assertEquals(3, list.size());
    }
    @Test
    void getFirstFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IllegalStateException.class, list::getFirst);
    }

    @Test
    void getFirstFromSingleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(10);

        assertEquals(10, list.getFirst());
    }

    @Test
    void getFirstFromMultipleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(20);
        list.addFirst(10);

        assertEquals(10, list.getFirst());
    }
    @Test
    void addLastToEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
    }

    @Test
    void addLastToNonEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(10);
        list.addLast(20);

        assertEquals(2, list.size());
        assertEquals(10, list.getFirst());
    }

    @Test
    void addLastMultipleTimes() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(3, list.size());
        assertEquals(10, list.getFirst());
    }

    @Test
    void addFirstAndAddLastTogether() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);

        assertEquals(4, list.size());
        assertEquals(10, list.getFirst());
    }
    @Test
    void getLastFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IllegalStateException.class, list::getLast);
    }

    @Test
    void getLastFromSingleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(10);

        assertEquals(10, list.getLast());
    }

    @Test
    void getLastFromMultipleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.getLast());
    }

    @Test
    void getLastAfterAddingAtBothEnds() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);

        assertEquals(40, list.getLast());
    }
    @Test
    void removeFirstFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IllegalStateException.class, list::removeFirst);
    }

    @Test
    void removeFirstFromSingleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(10);

        assertEquals(10, list.removeFirst());
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void removeFirstFromMultipleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(10, list.removeFirst());
        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
    }

    @Test
    void removeFirstUntilListBecomesEmpty() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);

        assertEquals(10, list.removeFirst());
        assertEquals(20, list.removeFirst());

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }
    @Test
    void removeLastFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IllegalStateException.class, list::removeLast);
    }

    @Test
    void removeLastFromSingleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertEquals(10, list.removeLast());
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void removeLastFromMultipleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.removeLast());
        assertEquals(2, list.size());
        assertEquals(20, list.getLast());
    }

    @Test
    void removeLastUntilListBecomesEmpty() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);

        assertEquals(20, list.removeLast());
        assertEquals(10, list.removeLast());

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void removeLastAfterAddingAtBothEnds() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addFirst(20);
        list.addLast(30);
        list.addFirst(10);
        list.addLast(40);

        assertEquals(40, list.removeLast());
        assertEquals(30, list.getLast());
        assertEquals(3, list.size());
    }
    @Test
    void getFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(0));
    }

    @Test
    void getFirstElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(10, list.get(0));
    }

    @Test
    void getLastElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(30, list.get(2));
    }

    @Test
    void getElementUsingForwardTraversal() {
        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 10; i <= 50; i += 10) {
            list.addLast(i);
        }

        assertEquals(20, list.get(1));
    }

    @Test
    void getElementUsingBackwardTraversal() {
        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 10; i <= 50; i += 10) {
            list.addLast(i);
        }

        assertEquals(40, list.get(3));
    }

    @Test
    void getWithNegativeIndexShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(-1));
    }

    @Test
    void getWithIndexEqualToSizeShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(1));
    }
    @Test
    void insertIntoEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.insert(0, 10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void insertAtBeginning() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(20);
        list.addLast(30);

        list.insert(0, 10);

        assertEquals(10, list.getFirst());
        assertEquals(3, list.size());
    }

    @Test
    void insertAtEnd() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.insert(2, 30);

        assertEquals(30, list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    void insertInMiddle() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.insert(1, 15);

        assertEquals(15, list.get(1));
        assertEquals(4, list.size());
    }

    @Test
    void insertAtInvalidNegativeIndex() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.insert(-1, 10));
    }

    @Test
    void insertBeyondValidIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.insert(2, 20));
    }

    @Test
    void insertAtIndexEqualToSize() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        list.insert(2, 30);

        assertEquals(30, list.getLast());
        assertEquals(3, list.size());
    }
    @Test
    void removeFromEmptyListShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(0));
    }

    @Test
    void removeFirstUsingIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(10, list.remove(0));
        assertEquals(20, list.getFirst());
        assertEquals(1, list.size());
    }

    @Test
    void removeLastUsingIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(20, list.remove(1));
        assertEquals(10, list.getLast());
        assertEquals(1, list.size());
    }

    @Test
    void removeMiddleUsingIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        assertEquals(30, list.remove(2));
        assertEquals(3, list.size());
        assertEquals(20, list.get(1));
        assertEquals(40, list.get(2));
    }

    @Test
    void removeOnlyElementUsingIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertEquals(10, list.remove(0));
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void removeWithNegativeIndexShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(-1));
    }

    @Test
    void removeWithIndexEqualToSizeShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(1));
    }
    @Test
    void searchInEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertEquals(-1, list.search(10));
    }

    @Test
    void searchFirstElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(0, list.search(10));
    }

    @Test
    void searchMiddleElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(1, list.search(20));
    }

    @Test
    void searchLastElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertEquals(2, list.search(30));
    }

    @Test
    void searchNonExistingElement() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        assertEquals(-1, list.search(100));
    }

    @Test
    void searchDuplicateValuesReturnsFirstOccurrence() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(10);

        assertEquals(0, list.search(10));
    }
    @Test
    void containsInEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        assertFalse(list.contains(10));
    }

    @Test
    void containsExistingElement() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        assertTrue(list.contains(20));
    }

    @Test
    void containsNonExistingElement() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);

        assertFalse(list.contains(100));
    }

    @Test
    void containsDuplicateElement() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(10);

        assertTrue(list.contains(10));
    }
    @Test
    void clearEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void clearSingleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addFirst(10);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void clearMultipleNodeList() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void addElementsAfterClear() {
        DoublyLinkedList list = new DoublyLinkedList();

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
    void printForwardShouldDisplayElementsInOrder() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        try {
            list.printForward();

            assertEquals(
                    "Forward: 10-->20-->30-->null",
                    output.toString().trim()
            );
        } finally {
            System.setOut(System.out);
        }
    }
    @Test
    void iteratorShouldReturnFalseForEmptyList() {
        DoublyLinkedList list = new DoublyLinkedList();

        Iterator<Integer> iterator = list.iterator();

        assertFalse(iterator.hasNext());
    }

    @Test
    void iteratorShouldTraverseAllElementsInForwardOrder() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> iterator = list.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(10, iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(20, iterator.next());

        assertTrue(iterator.hasNext());
        assertEquals(30, iterator.next());

        assertFalse(iterator.hasNext());
    }

    @Test
    void iteratorNextShouldThrowExceptionWhenExhausted() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());

        assertThrows(
                NoSuchElementException.class,
                iterator::next
        );
    }

    @Test
    void multipleIteratorsShouldMaintainIndependentState() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> first = list.iterator();
        Iterator<Integer> second = list.iterator();

        assertEquals(10, first.next());
        assertEquals(10, second.next());

        assertEquals(20, first.next());
        assertEquals(20, second.next());
    }

    @Test
    void iterationShouldNotModifyTheList() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            iterator.next();
        }

        assertEquals(3, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(30, list.getLast());
    }
    @Test
    void enhancedForLoop() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        List<Integer> result = new ArrayList<>();
        for(int val:list){
            result.add(val);
        }
        assertEquals(List.of(10, 20, 30), result);
    }
    @Test
    void iteratorShouldThrowExceptionWhenElementAddedAfterIteratorCreation() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        Iterator<Integer> iterator = list.iterator();

        list.addLast(30);

        assertThrows(
                ConcurrentModificationException.class,
                iterator::next
        );
    }

    @Test
    void iteratorShouldThrowExceptionWhenElementRemovedAfterIteratorCreation() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);

        Iterator<Integer> iterator = list.iterator();

        list.removeFirst();

        assertThrows(
                ConcurrentModificationException.class,
                iterator::next
        );
    }

    @Test
    void iteratorHasNextShouldDetectStructuralModification() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        Iterator<Integer> iterator = list.iterator();

        list.addLast(20);

        assertThrows(
                ConcurrentModificationException.class,
                iterator::hasNext
        );
    }
    @Test
    void setShouldUpdateElementAtIndex() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        list.set(1, 200);

        assertEquals(200, list.get(1));
        assertEquals(3, list.size());
    }
    @Test
    void iteratorRemoveShouldRemoveHead() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(10, iterator.next());
        iterator.remove();

        assertEquals(2, list.size());
        assertEquals(20, list.getFirst());
        assertEquals(30, list.getLast());
    }

    @Test
    void iteratorRemoveShouldRemoveTail() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.next();
        assertEquals(30, iterator.next());

        iterator.remove();

        assertEquals(2, list.size());
        assertEquals(20, list.getLast());
    }

    @Test
    void iteratorRemoveShouldRemoveMiddleNode() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        assertEquals(20, iterator.next());

        iterator.remove();

        assertEquals(2, list.size());
        assertEquals(List.of(10, 30), collectElements(list));
    }

    @Test
    void iteratorRemoveShouldRemoveOnlyNode() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.remove();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void iteratorRemoveBeforeNextShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        Iterator<Integer> iterator = list.iterator();

        assertThrows(IllegalStateException.class, iterator::remove);
    }

    @Test
    void iteratorRemoveTwiceShouldThrowException() {
        DoublyLinkedList list = new DoublyLinkedList();
        list.addLast(10);

        Iterator<Integer> iterator = list.iterator();

        iterator.next();
        iterator.remove();

        assertThrows(IllegalStateException.class, iterator::remove);
    }
    private List<Integer> collectElements(DoublyLinkedList list) {
        List<Integer> result = new ArrayList<>();

        for (int value : list) {
            result.add(value);
        }

        return result;
    }
    @Test
    void iteratorShouldRemoveElementsWhileTraversing() {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(15);
        list.addLast(20);
        list.addLast(25);
        list.addLast(30);
        list.addLast(35);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            int value = iterator.next();

            if (value % 2 == 0) {
                iterator.remove();
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int value : list) {
            result.add(value);
        }

        assertEquals(List.of(15, 25, 35), result);
        assertEquals(3, list.size());
    }

}