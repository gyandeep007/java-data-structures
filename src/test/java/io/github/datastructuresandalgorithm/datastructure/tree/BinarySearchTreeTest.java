
package io.github.datastructuresandalgorithm.datastructure.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    private BinarySearchTree bst;

    @BeforeEach
    void setUp() {
        bst = new BinarySearchTree();
    }

    @Test
    void shouldInsertRootIntoEmptyTree() {
        assertTrue(bst.insert(50));
    }

    @Test
    void shouldInsertSmallerValue() {
        bst.insert(50);

        assertTrue(bst.insert(30));
    }

    @Test
    void shouldInsertGreaterValue() {
        bst.insert(50);

        assertTrue(bst.insert(70));
    }

    @Test
    void shouldInsertMultipleValues() {
        assertTrue(bst.insert(50));
        assertTrue(bst.insert(30));
        assertTrue(bst.insert(70));
        assertTrue(bst.insert(20));
        assertTrue(bst.insert(40));
        assertTrue(bst.insert(60));
        assertTrue(bst.insert(80));
    }

    @Test
    void shouldRejectDuplicateRootValue() {
        assertTrue(bst.insert(50));

        assertFalse(bst.insert(50));
    }

    @Test
    void shouldRejectDuplicateValueInLeftSubtree() {
        bst.insert(50);
        bst.insert(30);

        assertFalse(bst.insert(30));
    }

    @Test
    void shouldRejectDuplicateValueInRightSubtree() {
        bst.insert(50);
        bst.insert(70);

        assertFalse(bst.insert(70));
    }

    @Test
    void shouldInsertNegativeValues() {
        assertTrue(bst.insert(-50));
        assertTrue(bst.insert(-100));
        assertTrue(bst.insert(-25));
    }

    @Test
    void shouldInsertZero() {
        assertTrue(bst.insert(0));
    }

    @Test
    void shouldInsertNegativeZeroAndPositiveValues() {
        assertTrue(bst.insert(0));
        assertTrue(bst.insert(-10));
        assertTrue(bst.insert(10));
    }

    @Test
    void shouldInsertValuesThatCreateLeftSkewedTree() {
        assertTrue(bst.insert(50));
        assertTrue(bst.insert(40));
        assertTrue(bst.insert(30));
        assertTrue(bst.insert(20));
        assertTrue(bst.insert(10));
    }

    @Test
    void shouldInsertValuesThatCreateRightSkewedTree() {
        assertTrue(bst.insert(10));
        assertTrue(bst.insert(20));
        assertTrue(bst.insert(30));
        assertTrue(bst.insert(40));
        assertTrue(bst.insert(50));
    }

    @Test
    void shouldAllowInsertionAfterRejectingDuplicate() {
        assertTrue(bst.insert(50));
        assertFalse(bst.insert(50));

        assertTrue(bst.insert(30));
        assertTrue(bst.insert(70));
    }

    @Test
    void shouldAllowIntegerBoundaryValues() {
        assertTrue(bst.insert(Integer.MIN_VALUE));
        assertTrue(bst.insert(Integer.MAX_VALUE));
        assertTrue(bst.insert(0));
    }

    @Test
    void shouldFindRootValue() {
        bst.insert(50);

        assertTrue(bst.search(50));
    }

    @Test
    void shouldFindValueInLeftSubtree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(20);

        assertTrue(bst.search(20));
    }

    @Test
    void shouldFindValueInRightSubtree() {
        bst.insert(50);
        bst.insert(70);
        bst.insert(80);

        assertTrue(bst.search(80));
    }

    @Test
    void shouldFindValueInMiddleOfTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertTrue(bst.search(60));
    }

    @Test
    void shouldReturnFalseWhenValueDoesNotExist() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);

        assertFalse(bst.search(40));
    }

    @Test
    void shouldReturnFalseWhenSearchingEmptyTree() {
        assertFalse(bst.search(50));
    }

    @Test
    void shouldFindNegativeValue() {
        bst.insert(0);
        bst.insert(-10);
        bst.insert(-20);

        assertTrue(bst.search(-20));
    }

    @Test
    void shouldFindZero() {
        bst.insert(50);
        bst.insert(0);

        assertTrue(bst.search(0));
    }

    @Test
    void shouldReturnFalseForMissingValueInSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertFalse(bst.search(50));
    }

    @Test
    void shouldFindIntegerBoundaryValues() {
        bst.insert(0);
        bst.insert(Integer.MIN_VALUE);
        bst.insert(Integer.MAX_VALUE);

        assertTrue(bst.search(Integer.MIN_VALUE));
        assertTrue(bst.search(Integer.MAX_VALUE));
    }

    @Test
    void shouldFindMinimumInSingleNodeTree() {
        bst.insert(50);

        assertEquals(50, bst.findMin());
    }

    @Test
    void shouldFindMinimumInBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(20, bst.findMin());
    }

    @Test
    void shouldFindMinimumInLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(20, bst.findMin());
    }

    @Test
    void shouldFindMinimumInRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(10, bst.findMin());
    }

    @Test
    void shouldFindMinimumWithNegativeValues() {
        bst.insert(-10);
        bst.insert(-50);
        bst.insert(-20);

        assertEquals(-50, bst.findMin());
    }

    @Test
    void shouldFindMinimumWhenZeroIsPresent() {
        bst.insert(10);
        bst.insert(0);
        bst.insert(20);

        assertEquals(0, bst.findMin());
    }

    @Test
    void shouldThrowExceptionWhenFindingMinimumInEmptyTree() {
        assertThrows(
                NoSuchElementException.class,
                () -> bst.findMin()
        );
    }

    @Test
    void shouldFindMaximumInSingleNodeTree() {
        bst.insert(50);

        assertEquals(50, bst.findMax());
    }

    @Test
    void shouldFindMaximumInBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(80, bst.findMax());
    }

    @Test
    void shouldFindMaximumInLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(50, bst.findMax());
    }

    @Test
    void shouldFindMaximumInRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(40, bst.findMax());
    }

    @Test
    void shouldFindMaximumWithNegativeValues() {
        bst.insert(-10);
        bst.insert(-50);
        bst.insert(-20);

        assertEquals(-10, bst.findMax());
    }

    @Test
    void shouldFindMaximumWhenZeroIsPresent() {
        bst.insert(-10);
        bst.insert(0);
        bst.insert(20);

        assertEquals(20, bst.findMax());
    }

    @Test
    void shouldThrowExceptionWhenFindingMaximumInEmptyTree() {
        assertThrows(
                NoSuchElementException.class,
                () -> bst.findMax()
        );
    }

    @Test
    void shouldDeleteLeafNode() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);

        bst.delete(30);

        assertFalse(bst.search(30));
        assertTrue(bst.search(50));
        assertTrue(bst.search(70));
    }

    @Test
    void shouldDeleteNodeWithOnlyLeftChild() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(20);

        bst.delete(30);

        assertFalse(bst.search(30));
        assertTrue(bst.search(20));
        assertTrue(bst.search(50));
        assertEquals(20, bst.findMin());
    }

    @Test
    void shouldDeleteNodeWithOnlyRightChild() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(40);

        bst.delete(30);

        assertFalse(bst.search(30));
        assertTrue(bst.search(40));
        assertTrue(bst.search(50));
        assertEquals(40, bst.findMin());
    }

    @Test
    void shouldDeleteNodeWithTwoChildren() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(30);

        assertFalse(bst.search(30));
        assertTrue(bst.search(20));
        assertTrue(bst.search(40));
        assertTrue(bst.search(50));
        assertTrue(bst.search(70));
        assertEquals(20, bst.findMin());
        assertEquals(80, bst.findMax());
    }

    @Test
    void shouldDeleteRootWithOneChild() {
        bst.insert(50);
        bst.insert(30);

        bst.delete(50);

        assertFalse(bst.search(50));
        assertTrue(bst.search(30));
        assertEquals(30, bst.findMin());
        assertEquals(30, bst.findMax());
    }

    @Test
    void shouldDeleteRootWithTwoChildren() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(50);

        assertFalse(bst.search(50));
        assertTrue(bst.search(30));
        assertTrue(bst.search(70));
        assertEquals(20, bst.findMin());
        assertEquals(80, bst.findMax());
    }

    @Test
    void shouldDeleteOnlyNodeInTree() {
        bst.insert(50);

        bst.delete(50);

        assertFalse(bst.search(50));
        assertThrows(
                NoSuchElementException.class,
                () -> bst.findMin()
        );
        assertThrows(
                NoSuchElementException.class,
                () -> bst.findMax()
        );
    }

    @Test
    void shouldThrowExceptionWhenDeletingMissingValue() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);

        assertThrows(
                NoSuchElementException.class,
                () -> bst.delete(100)
        );

        assertTrue(bst.search(50));
        assertTrue(bst.search(30));
        assertTrue(bst.search(70));
    }

    @Test
    void shouldThrowExceptionWhenDeletingFromEmptyTree() {
        assertThrows(
                NoSuchElementException.class,
                () -> bst.delete(50)
        );
    }

    @Test
    void shouldDeleteMultipleNodesSequentially() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(20);
        bst.delete(30);
        bst.delete(70);

        assertFalse(bst.search(20));
        assertFalse(bst.search(30));
        assertFalse(bst.search(70));

        assertTrue(bst.search(40));
        assertTrue(bst.search(50));
        assertTrue(bst.search(60));
        assertTrue(bst.search(80));

        assertEquals(40, bst.findMin());
        assertEquals(80, bst.findMax());
    }

    @Test
    void shouldReturnInorderTraversalForBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(
                List.of(20, 30, 40, 50, 60, 70, 80),
                bst.inorderTraversal()
        );
    }

    @Test
    void shouldReturnInorderTraversalForEmptyTree() {
        assertEquals(List.of(), bst.inorderTraversal());
    }

    @Test
    void shouldReturnInorderTraversalForSingleNodeTree() {
        bst.insert(50);

        assertEquals(List.of(50), bst.inorderTraversal());
    }

    @Test
    void shouldReturnInorderTraversalForLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(
                List.of(20, 30, 40, 50),
                bst.inorderTraversal()
        );
    }

    @Test
    void shouldReturnInorderTraversalForRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(
                List.of(10, 20, 30, 40),
                bst.inorderTraversal()
        );
    }

    @Test
    void shouldReturnSortedTraversalAfterDeletion() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(50);
        bst.delete(30);

        assertEquals(
                List.of(20, 40, 60, 70, 80),
                bst.inorderTraversal()
        );
    }

    @Test
    void shouldReturnPreorderTraversalForBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(
                List.of(50, 30, 20, 40, 70, 60, 80),
                bst.preorderTraversal()
        );
    }

    @Test
    void shouldReturnPreorderTraversalForEmptyTree() {
        assertEquals(List.of(), bst.preorderTraversal());
    }

    @Test
    void shouldReturnPreorderTraversalForSingleNodeTree() {
        bst.insert(50);

        assertEquals(List.of(50), bst.preorderTraversal());
    }

    @Test
    void shouldReturnPreorderTraversalForLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(
                List.of(50, 40, 30, 20),
                bst.preorderTraversal()
        );
    }

    @Test
    void shouldReturnPreorderTraversalForRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(
                List.of(10, 20, 30, 40),
                bst.preorderTraversal()
        );
    }

    @Test
    void shouldReturnPreorderTraversalAfterDeletion() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(50);

        assertEquals(
                List.of(40, 30, 20, 70, 60, 80),
                bst.preorderTraversal()
        );
    }

    @Test
    void shouldReturnPostorderTraversalForBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(
                List.of(20, 40, 30, 60, 80, 70, 50),
                bst.postorderTraversal()
        );
    }

    @Test
    void shouldReturnPostorderTraversalForEmptyTree() {
        assertEquals(List.of(), bst.postorderTraversal());
    }

    @Test
    void shouldReturnPostorderTraversalForSingleNodeTree() {
        bst.insert(50);

        assertEquals(List.of(50), bst.postorderTraversal());
    }

    @Test
    void shouldReturnPostorderTraversalForLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(
                List.of(20, 30, 40, 50),
                bst.postorderTraversal()
        );
    }

    @Test
    void shouldReturnPostorderTraversalForRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(
                List.of(40, 30, 20, 10),
                bst.postorderTraversal()
        );
    }

    @Test
    void shouldReturnPostorderTraversalAfterDeletion() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(50);

        assertEquals(
                List.of(20, 30, 60, 80, 70, 40),
                bst.postorderTraversal()
        );
    }

    @Test
    void shouldReturnLevelOrderTraversalForBalancedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        assertEquals(
                List.of(50, 30, 70, 20, 40, 60, 80),
                bst.levelOrderTraversal()
        );
    }

    @Test
    void shouldReturnEmptyListForEmptyTree() {
        assertEquals(List.of(), bst.levelOrderTraversal());
    }

    @Test
    void shouldReturnLevelOrderTraversalForSingleNodeTree() {
        bst.insert(50);

        assertEquals(
                List.of(50),
                bst.levelOrderTraversal()
        );
    }

    @Test
    void shouldReturnLevelOrderTraversalForLeftSkewedTree() {
        bst.insert(50);
        bst.insert(40);
        bst.insert(30);
        bst.insert(20);

        assertEquals(
                List.of(50, 40, 30, 20),
                bst.levelOrderTraversal()
        );
    }

    @Test
    void shouldReturnLevelOrderTraversalForRightSkewedTree() {
        bst.insert(10);
        bst.insert(20);
        bst.insert(30);
        bst.insert(40);

        assertEquals(
                List.of(10, 20, 30, 40),
                bst.levelOrderTraversal()
        );
    }

    @Test
    void shouldReturnLevelOrderTraversalAfterDeletion() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        bst.delete(50);

        assertEquals(
                List.of(40, 30, 70, 20, 60, 80),
                bst.levelOrderTraversal()
        );
    }

    @Test
    void shouldReturnTrueWhenTreeIsEmpty() {
        assertTrue(bst.isEmpty());
    }

    @Test
    void shouldReturnFalseWhenTreeHasElements() {
        bst.insert(50);

        assertFalse(bst.isEmpty());
    }

    @Test
    void shouldClearPopulatedTree() {
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);

        bst.clear();

        assertTrue(bst.isEmpty());
        assertEquals(List.of(), bst.inorderTraversal());
    }

    @Test
    void shouldAllowInsertionAfterClear() {
        bst.insert(50);
        bst.insert(30);

        bst.clear();

        assertTrue(bst.insert(100));
        assertTrue(bst.search(100));
        assertEquals(List.of(100), bst.inorderTraversal());
    }

    @Test
    void shouldClearEmptyTreeWithoutError() {
        bst.clear();

        assertTrue(bst.isEmpty());
    }

    @Test
    void shouldAllowRepeatedClearOperations() {
        bst.insert(50);
        bst.clear();
        bst.clear();

        assertTrue(bst.isEmpty());
    }


}
