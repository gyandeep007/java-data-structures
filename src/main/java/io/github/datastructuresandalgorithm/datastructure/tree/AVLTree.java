package io.github.datastructuresandalgorithm.datastructure.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class AVLTree {
    private Node root;

    public boolean insert(int key) {
        InsertResult result = insert(root, key);
        root = result.node;
        return result.inserted;
    }
    private InsertResult insert(Node node, int key){
        if(node == null){
            Node temp = new Node(key);
            return new InsertResult(temp,true);
        }
        if(key == node.key){
            return new InsertResult(node,false);
        }
        if (key < node.key) {
            InsertResult result = insert(node.left, key);

            if (!result.inserted) {
                return new InsertResult(node, false);
            }

            node.left = result.node;
        }else{
            InsertResult result = insert(node.right, key);
            if (!result.inserted) {
                return new InsertResult(node, false);
            }

            node.right = result.node;
        }
        node = rebalance(node);
        return new InsertResult(node, true);
    }

    public boolean search(int key){
        return search(root,key);
    }
    private boolean search(Node node, int key){
        if(node == null){
            return false;
        }
        if(key == node.key){
            return true;
        }
        if (key < node.key) {
            return search(node.left, key);
        }
        return search(node.right, key);
    }
    public int findMin(){
        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
        return findMin(root).key;
    }
    private Node findMin(Node node){
        if(node.left == null){
            return node;
        }
        return findMin(node.left);
    }

    public int findMax(){
        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
        return findMax(root).key;
    }
    private Node findMax(Node node){
        if(node.right == null){
            return node;
        }
        return findMax(node.right);
    }

    public void delete(int key){
        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
      root =   delete(root,key);
    }
    private Node delete(Node node, int key){
        if (node == null) {
            throw new NoSuchElementException("Value not found");
        }
        if(key < node.key){
            node.left = delete(node.left, key);
        }else if(key > node.key){
            node.right = delete(node.right, key);
        }else {
            if(node.left == null){
                return node.right;
            }else if(node.right == null){
                return node.left;
            }else {
                Node predecessor = getPredecessor(node.left);
                node.key = predecessor.key;
                node.left = delete(node.left, predecessor.key);
            }

        }
       return rebalance(node);

    }

    private Node getPredecessor(Node node) {
        while(node.right != null){
            node = node.right;
        }
        return node;
    }


    private int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }
    private void updateHeight(Node node) {
        node.height = 1 + Math.max(
                height(node.left),
                height(node.right)
        );
    }
    private int balanceFactor(Node node) {
        if (node == null) {
            return 0;
        }

        return height(node.left) - height(node.right);
    }
    private Node rotateRight(Node node){
        Node left = node.left;
        node.left = left.right;
        left.right = node;
        updateHeight(node);
        updateHeight(left);
        return left;
    }
    private Node rotateLeft(Node node){
        Node right = node.right;
        node.right = right.left;
        right.left = node;
        updateHeight(node);
        updateHeight(right);
        return right;
    }
    private Node rotateLeftRight(Node node){
       node.left= rotateLeft(node.left);
       return rotateRight(node);

    }
    private Node rotateRightLeft(Node node){
         node.right = rotateRight(node.right);
      return   rotateLeft(node);

    }
    private Node rebalance(Node node) {
        updateHeight(node);

        int balance = balanceFactor(node);
        if (balance > 1) {
            if (balanceFactor(node.left) >= 0) {
                return rotateRight(node);       // LL
            } else {
                return rotateLeftRight(node);   // LR
            }
        }
        if (balance < -1) {
            if (balanceFactor(node.right) <= 0) {
                return rotateLeft(node);       // RR
            } else {
                return rotateRightLeft(node);  // RL
            }
        }
        // Rotation conditions will be added next.
        return node;
    }

    public List<Integer> inorderTraversal(){
        List<Integer> result = new ArrayList<>();
        inorderTraversal(root,result);
        return result;
    }
    private void inorderTraversal(Node node, List<Integer> result){
        if (node == null) {
            return;
        }
        inorderTraversal(node.left,result);
        result.add(node.key);
        inorderTraversal(node.right,result);
    }
    public boolean isEmpty() {
        return root == null;
    }
    private static class Node {
        private int key;
        private Node left;
        private Node right;
        private int height;

        private Node(int key) {
            this.key = key;
            this.height = 0;
        }
    }

    private static class InsertResult {
        private Node node;
        private boolean inserted;

        private InsertResult(Node node, boolean inserted) {
            this.node = node;
            this.inserted = inserted;
        }
    }
}
