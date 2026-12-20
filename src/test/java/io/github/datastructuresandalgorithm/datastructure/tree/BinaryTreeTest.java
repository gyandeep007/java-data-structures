package io.github.datastructuresandalgorithm.datastructure.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    private BinaryTree tree;

    @BeforeEach
    void setUp() {
        tree = new BinaryTree();
    }
    @Test
    void insertRootShouldInsertRootIntoEmptyTree() {
        assertDoesNotThrow(() -> tree.insertRoot(10));
    }

    @Test
    void insertRootShouldThrowExceptionWhenRootAlreadyExists() {
        tree.insertRoot(10);

        assertThrows(
                IllegalStateException.class,
                () -> tree.insertRoot(20)
        );
    }
    @Test
    void insertLeftShouldInsertLeftChild() {
        tree.insertRoot(10);

        assertDoesNotThrow(() -> tree.insertLeft(10, 20));
    }

    @Test
    void insertRightShouldInsertRightChild() {
        tree.insertRoot(10);

        assertDoesNotThrow(() -> tree.insertRight(10, 30));
    }
    @Test
    void insertLeftShouldSupportNonRootParent() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        assertDoesNotThrow(() -> tree.insertLeft(20, 30));
    }
    @Test
    void insertRightShouldSupportNonRootParent() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        assertDoesNotThrow(() -> tree.insertRight(20, 30));
    }
    @Test
    void insertLeftShouldThrowExceptionWhenParentDoesNotExist() {
        tree.insertRoot(10);

        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insertLeft(99, 20)
        );
    }

    @Test
    void insertRightShouldThrowExceptionWhenParentDoesNotExist() {
        tree.insertRoot(10);

        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insertRight(99, 20)
        );
    }
    @Test
    void insertLeftShouldThrowExceptionWhenLeftChildAlreadyExists() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        assertThrows(
                IllegalStateException.class,
                () -> tree.insertLeft(10, 30)
        );
    }

    @Test
    void insertRightShouldThrowExceptionWhenRightChildAlreadyExists() {
        tree.insertRoot(10);
        tree.insertRight(10, 20);

        assertThrows(
                IllegalStateException.class,
                () -> tree.insertRight(10, 30)
        );
    }
    @Test
    void shouldAllowDuplicateValuesInDifferentPositions() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 20);
        tree.insertLeft(20, 30);

        assertDoesNotThrow(() -> tree.insertRight(20, 40));
    }
    @Test
    void insertLeftShouldThrowExceptionWhenTreeIsEmpty() {
        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insertLeft(10, 20)
        );
    }

    @Test
    void insertRightShouldThrowExceptionWhenTreeIsEmpty() {
        assertThrows(
                IllegalArgumentException.class,
                () -> tree.insertRight(10, 20)
        );
    }
    @Test
    void containsShouldReturnTrueForExistingValue() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);

        assertTrue(tree.contains(20));
    }

    @Test
    void containsShouldReturnFalseForMissingValue() {
        tree.insertRoot(10);

        assertFalse(tree.contains(99));
    }

    @Test
    void containsShouldReturnFalseForEmptyTree() {
        assertFalse(tree.contains(10));
    }
    @Test
    void preorderShouldReturnNodesInRootLeftRightOrder() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(
                List.of(10, 20, 40, 50, 30),
                tree.preorder()
        );
    }

    @Test
    void preorderShouldReturnEmptyListForEmptyTree() {
        assertTrue(tree.preorder().isEmpty());
    }

    @Test
    void preorderShouldWorkForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(List.of(10), tree.preorder());
    }
    @Test
    void inorderShouldReturnNodesInLeftRootRightOrder() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(
                List.of(40, 20, 50, 10, 30),
                tree.inorder()
        );
    }

    @Test
    void inorderShouldReturnEmptyListForEmptyTree() {
        assertTrue(tree.inorder().isEmpty());
    }

    @Test
    void inorderShouldWorkForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(List.of(10), tree.inorder());
    }
    @Test
    void postorderShouldReturnNodesInLeftRightRootOrder() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(
                List.of(40, 50, 20, 30, 10),
                tree.postorder()
        );
    }

    @Test
    void postorderShouldReturnEmptyListForEmptyTree() {
        assertTrue(tree.postorder().isEmpty());
    }

    @Test
    void postorderShouldWorkForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(List.of(10), tree.postorder());
    }
    @Test
    void levelOrderShouldReturnNodesLevelByLevel() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(
                List.of(10, 20, 30, 40, 50),
                tree.levelOrder()
        );
    }

    @Test
    void levelOrderShouldReturnEmptyListForEmptyTree() {
        assertTrue(tree.levelOrder().isEmpty());
    }

    @Test
    void levelOrderShouldWorkForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(List.of(10), tree.levelOrder());
    }
    @Test
    void heightShouldReturnMinusOneForEmptyTree() {
        assertEquals(-1, tree.height());
    }

    @Test
    void heightShouldReturnZeroForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(0, tree.height());
    }

    @Test
    void heightShouldReturnTwoForBalancedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(2, tree.height());
    }

    @Test
    void heightShouldReturnThreeForSkewedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertLeft(20, 30);
        tree.insertLeft(30, 40);

        assertEquals(3, tree.height());
    }
    @Test
    void countShouldReturnZeroForEmptyTree() {
        assertEquals(0, tree.count());
    }

    @Test
    void countShouldReturnOneForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(1, tree.count());
    }

    @Test
    void countShouldReturnCorrectCountForBalancedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        assertEquals(5, tree.count());
    }

    @Test
    void countShouldReturnCorrectCountForSkewedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertLeft(20, 30);
        tree.insertLeft(30, 40);

        assertEquals(4, tree.count());
    }
    @Test
    void leafCountShouldReturnZeroForEmptyTree() {
        assertEquals(0, tree.leafCount());
    }

    @Test
    void leafCountShouldReturnOneForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(1, tree.leafCount());
    }

    @Test
    void leafCountShouldReturnThreeForTreeWithThreeLeaves() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);
        tree.insertRight(30, 60);

        assertEquals(3, tree.leafCount());
    }

    @Test
    void leafCountShouldReturnOneForSkewedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertLeft(20, 30);
        tree.insertLeft(30, 40);

        assertEquals(1, tree.leafCount());
    }
    @Test
    void internalCountShouldReturnZeroForEmptyTree() {
        assertEquals(0, tree.internalCount());
    }

    @Test
    void internalCountShouldReturnZeroForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(0, tree.internalCount());
    }

    @Test
    void internalCountShouldReturnThreeForTreeWithThreeInternalNodes() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);
        tree.insertRight(30, 60);

        assertEquals(3, tree.internalCount());
    }

    @Test
    void internalCountShouldReturnThreeForSkewedTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertLeft(20, 30);
        tree.insertLeft(30, 40);

        assertEquals(3, tree.internalCount());
    }
    @Test
    void maxShouldThrowExceptionForEmptyTree() {
        assertThrows(NoSuchElementException.class, () -> tree.max());
    }

    @Test
    void maxShouldReturnRootValueForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(10, tree.max());
    }

    @Test
    void maxShouldReturnLargestValueFromEntireTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 40);
        tree.insertRight(10, 30);
        tree.insertLeft(40, 20);
        tree.insertRight(40, 50);
        tree.insertRight(30, 60);

        assertEquals(60, tree.max());
    }

    @Test
    void maxShouldHandleNegativeValues() {
        tree.insertRoot(-10);
        tree.insertLeft(-10, -40);
        tree.insertRight(-10, -20);

        assertEquals(-10, tree.max());
    }

    @Test
    void maxShouldHandleIntegerMinValue() {
        tree.insertRoot(Integer.MIN_VALUE);

        assertEquals(Integer.MIN_VALUE, tree.max());
    }
    @Test
    void minShouldThrowExceptionForEmptyTree() {
        assertThrows(NoSuchElementException.class, () -> tree.min());
    }

    @Test
    void minShouldReturnRootValueForSingleNodeTree() {
        tree.insertRoot(10);

        assertEquals(10, tree.min());
    }

    @Test
    void minShouldReturnSmallestValueFromEntireTree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 40);
        tree.insertRight(10, 30);
        tree.insertLeft(40, 20);
        tree.insertRight(40, 50);
        tree.insertRight(30, 5);

        assertEquals(5, tree.min());
    }

    @Test
    void minShouldHandlePositiveValues() {
        tree.insertRoot(50);
        tree.insertLeft(50, 20);
        tree.insertRight(50, 30);

        assertEquals(20, tree.min());
    }

    @Test
    void minShouldHandleIntegerMaxValue() {
        tree.insertRoot(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, tree.min());
    }
    @Test
    void deleteSubtreeShouldThrowExceptionForEmptyTree() {
        assertThrows(NoSuchElementException.class,
                () -> tree.deleteSubtree(10));
    }

    @Test
    void deleteSubtreeShouldDeleteEntireTreeWhenRootMatches() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);

        tree.deleteSubtree(10);

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.count());
    }

    @Test
    void deleteSubtreeShouldDeleteLeftSubtree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        tree.deleteSubtree(20);

        assertFalse(tree.contains(20));
        assertFalse(tree.contains(40));
        assertFalse(tree.contains(50));
        assertTrue(tree.contains(30));
        assertEquals(2, tree.count());
    }

    @Test
    void deleteSubtreeShouldDeleteRightSubtree() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(30, 40);
        tree.insertRight(30, 50);

        tree.deleteSubtree(30);

        assertFalse(tree.contains(30));
        assertFalse(tree.contains(40));
        assertFalse(tree.contains(50));
        assertTrue(tree.contains(20));
        assertEquals(2, tree.count());
    }

    @Test
    void deleteSubtreeShouldDeleteOnlyLeafNode() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);

        tree.deleteSubtree(20);

        assertFalse(tree.contains(20));
        assertTrue(tree.contains(10));
        assertTrue(tree.contains(30));
        assertEquals(2, tree.count());
    }

    @Test
    void deleteSubtreeShouldThrowExceptionWhenValueDoesNotExist() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        assertThrows(NoSuchElementException.class,
                () -> tree.deleteSubtree(99));

        assertEquals(2, tree.count());
    }

    @Test
    void deleteSubtreeShouldRemoveFirstMatchingDuplicateUsingLeftFirstDfs() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);

        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        tree.insertLeft(30, 20);

        tree.deleteSubtree(20);

        assertFalse(tree.contains(40));
        assertFalse(tree.contains(50));

        assertTrue(tree.contains(20));
        assertTrue(tree.contains(30));

        assertEquals(3, tree.count());
    }

    @Test
    void deleteSubtreeShouldAllowInsertionAfterDeletingRoot() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        tree.deleteSubtree(10);

        tree.insertRoot(100);

        assertEquals(100, tree.getRootValue());
        assertEquals(1, tree.count());
    }
    @Test
    void clearShouldMakeTreeEmpty() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);

        tree.clear();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.count());
    }

    @Test
    void clearShouldWorkForEmptyTree() {
        tree.clear();

        assertTrue(tree.isEmpty());
    }

    @Test
    void clearShouldAllowInsertionAfterClearing() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);

        tree.clear();
        tree.insertRoot(100);

        assertEquals(List.of(100), tree.preorder());
    }

    @Test
    void clearShouldRemoveAllNodesIncludingDeepDescendants() {
        tree.insertRoot(10);
        tree.insertLeft(10, 20);
        tree.insertRight(10, 30);
        tree.insertLeft(20, 40);
        tree.insertRight(20, 50);

        tree.clear();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.count());
        assertTrue(tree.preorder().isEmpty());
    }
}