
package io.github.datastructuresandalgorithm.datastructure.tree;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class AVLTreeTest {

    @Test
    void shouldCreateEmptyTree() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.isEmpty());
        assertEquals(List.of(), tree.inorderTraversal());
    }

    @Test
    void shouldInsertFirstElement() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.insert(10));

        assertFalse(tree.isEmpty());
        assertEquals(List.of(10), tree.inorderTraversal());
    }

    @Test
    void shouldInsertMultipleElementsInSortedOrder() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.insert(30));
        assertTrue(tree.insert(10));
        assertTrue(tree.insert(20));

        assertEquals(List.of(10, 20, 30), tree.inorderTraversal());
    }

    @Test
    void shouldRejectDuplicateValues() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.insert(10));
        assertTrue(tree.insert(20));
        assertFalse(tree.insert(10));

        assertEquals(List.of(10, 20), tree.inorderTraversal());
    }

    @Test
    void shouldHandleNegativeAndZeroValues() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.insert(-10));
        assertTrue(tree.insert(0));
        assertTrue(tree.insert(-20));

        assertEquals(List.of(-20, -10, 0), tree.inorderTraversal());
    }

    @Test
    void shouldHandleRepeatedInsertions() {
        AVLTree tree = new AVLTree();

        assertTrue(tree.insert(50));
        assertTrue(tree.insert(30));
        assertTrue(tree.insert(70));
        assertTrue(tree.insert(20));
        assertTrue(tree.insert(40));
        assertTrue(tree.insert(60));
        assertTrue(tree.insert(80));

        assertFalse(tree.insert(50));
        assertFalse(tree.insert(30));

        assertEquals(
                List.of(20, 30, 40, 50, 60, 70, 80),
                tree.inorderTraversal()
        );
    }

    @Test
    void shouldPerformLLRotation() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(10);

        assertEquals(List.of(10, 20, 30), tree.inorderTraversal());
    }

    @Test
    void shouldPerformRRRotation() {
        AVLTree tree = new AVLTree();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);

        assertEquals(List.of(10, 20, 30), tree.inorderTraversal());
    }

    @Test
    void shouldPerformLRRotation() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertEquals(List.of(10, 20, 30), tree.inorderTraversal());
    }

    @Test
    void shouldPerformRLRotation() {
        AVLTree tree = new AVLTree();

        tree.insert(10);
        tree.insert(30);
        tree.insert(20);

        assertEquals(List.of(10, 20, 30), tree.inorderTraversal());
    }
    private void assertAVLInvariants(AVLTree tree) throws Exception {
        Field rootField = AVLTree.class.getDeclaredField("root");
        rootField.setAccessible(true);

        Object root = rootField.get(tree);

        assertAVLNode(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private int assertAVLNode(Object node, long min, long max)
            throws Exception {

        if (node == null) {
            return -1;
        }

        Class<?> nodeClass = node.getClass();

        Field keyField = nodeClass.getDeclaredField("key");
        Field leftField = nodeClass.getDeclaredField("left");
        Field rightField = nodeClass.getDeclaredField("right");
        Field heightField = nodeClass.getDeclaredField("height");

        keyField.setAccessible(true);
        leftField.setAccessible(true);
        rightField.setAccessible(true);
        heightField.setAccessible(true);

        int key = keyField.getInt(node);
        Object left = leftField.get(node);
        Object right = rightField.get(node);
        int storedHeight = heightField.getInt(node);

        assertTrue(key > min && key < max,
                "BST ordering violated at key " + key);

        int leftHeight = assertAVLNode(left, min, key);
        int rightHeight = assertAVLNode(right, key, max);

        int expectedHeight = 1 + Math.max(leftHeight, rightHeight);

        assertEquals(expectedHeight, storedHeight,
                "Incorrect stored height at key " + key);

        int balanceFactor = leftHeight - rightHeight;

        assertTrue(Math.abs(balanceFactor) <= 1,
                "AVL balance violated at key " + key);

        return expectedHeight;
    }
    @Test
    void shouldReturnFalseWhenSearchingEmptyTree() {
        AVLTree tree = new AVLTree();

        assertFalse(tree.search(10));
    }

    @Test
    void shouldFindExistingValue() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertTrue(tree.search(30));
        assertTrue(tree.search(10));
        assertTrue(tree.search(20));
    }

    @Test
    void shouldReturnFalseForMissingValue() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertFalse(tree.search(40));
    }

    @Test
    void shouldSearchNegativeAndZeroValues() {
        AVLTree tree = new AVLTree();

        tree.insert(-10);
        tree.insert(0);
        tree.insert(-20);

        assertTrue(tree.search(-10));
        assertTrue(tree.search(0));
        assertTrue(tree.search(-20));
        assertFalse(tree.search(10));
    }

    @Test
    void shouldSearchValuesAfterRotations() {
        AVLTree tree = new AVLTree();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);

        assertTrue(tree.search(10));
        assertTrue(tree.search(20));
        assertTrue(tree.search(30));
        assertFalse(tree.search(40));
    }
    @Test
    void shouldFindMinimumValue() {
        AVLTree tree = new AVLTree();

        tree.insert(40);
        tree.insert(20);
        tree.insert(60);
        tree.insert(10);
        tree.insert(30);
        tree.insert(5);

        assertEquals(5, tree.findMin());
    }

    @Test
    void shouldFindMaximumValue() {
        AVLTree tree = new AVLTree();

        tree.insert(40);
        tree.insert(20);
        tree.insert(60);
        tree.insert(10);
        tree.insert(30);
        tree.insert(70);

        assertEquals(70, tree.findMax());
    }

    @Test
    void shouldThrowExceptionWhenFindingMinimumInEmptyTree() {
        AVLTree tree = new AVLTree();

        assertThrows(NoSuchElementException.class, tree::findMin);
    }

    @Test
    void shouldThrowExceptionWhenFindingMaximumInEmptyTree() {
        AVLTree tree = new AVLTree();

        assertThrows(NoSuchElementException.class, tree::findMax);
    }

    @Test
    void shouldReturnSameValueForMinimumAndMaximumInSingleNodeTree() {
        AVLTree tree = new AVLTree();

        tree.insert(25);

        assertEquals(25, tree.findMin());
        assertEquals(25, tree.findMax());
    }

    @Test
    void shouldDeleteLeafNode() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(40);

        tree.delete(20);

        assertEquals(List.of(30, 40), tree.inorderTraversal());
        assertFalse(tree.search(20));
    }

    @Test
    void shouldDeleteNodeWithOnlyLeftChild() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(10);

        tree.delete(20);

        assertEquals(List.of(10, 30), tree.inorderTraversal());
    }

    @Test
    void shouldDeleteNodeWithOnlyRightChild() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(25);

        tree.delete(20);

        assertEquals(List.of(25, 30), tree.inorderTraversal());
    }

    @Test
    void shouldDeleteNodeWithTwoChildren() {
        AVLTree tree = new AVLTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);

        tree.delete(30);

        assertEquals(List.of(20, 40, 50, 70), tree.inorderTraversal());
    }

    @Test
    void shouldDeleteRootNode() {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(40);

        tree.delete(30);

        assertEquals(List.of(20, 40), tree.inorderTraversal());
    }

    @Test
    void shouldThrowExceptionWhenDeletingFromEmptyTree() {
        AVLTree tree = new AVLTree();

        assertThrows(NoSuchElementException.class, () -> tree.delete(10));
    }

    @Test
    void shouldThrowExceptionWhenDeletingMissingValue() {
        AVLTree tree = new AVLTree();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertThrows(NoSuchElementException.class, () -> tree.delete(50));
    }
    @Test
    void shouldPerformLLRotationAfterDeletion() throws Exception {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(10);
        tree.insert(25);

        tree.delete(40);

        assertEquals(
                List.of(10, 20, 25, 30),
                tree.inorderTraversal()
        );

        assertAVLInvariants(tree);
    }
    @Test
    void shouldPerformRRRotationAfterDeletion() throws Exception {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(35);
        tree.insert(50);

        tree.delete(20);

        assertEquals(
                List.of(30, 35, 40, 50),
                tree.inorderTraversal()
        );

        assertAVLInvariants(tree);
    }
    @Test
    void shouldPerformLRRotationAfterDeletion() throws Exception {
        AVLTree tree = new AVLTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(60);
        tree.insert(20);
        tree.insert(40);
        tree.insert(35);

        tree.delete(60);

        assertEquals(
                List.of(20, 30, 35, 40, 50),
                tree.inorderTraversal()
        );

        assertAVLInvariants(tree);
    }

    @Test
    void shouldPerformRLRotationAfterDeletion() throws Exception {
        AVLTree tree = new AVLTree();

        tree.insert(30);
        tree.insert(20);
        tree.insert(50);
        tree.insert(10);
        tree.insert(40);
        tree.insert(60);
        tree.insert(35);

        // Verify that the tree is balanced before deletion.
        assertAVLInvariants(tree);

        tree.delete(10);

        assertEquals(
                List.of(20, 30, 35, 40, 50, 60),
                tree.inorderTraversal()
        );

        assertAVLInvariants(tree);
    }
}
