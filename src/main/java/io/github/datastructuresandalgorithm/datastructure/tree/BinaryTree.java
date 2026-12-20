package io.github.datastructuresandalgorithm.datastructure.tree;

import java.util.*;

public class BinaryTree {
    private Node root;
    public void insertRoot(int value){
        if(root != null){
           throw new IllegalStateException("Root already exists");
        }
        root = new Node(value);
    }
    public void insertLeft(int parentValue, int childValue){
        Node parentNode = findNode(parentValue);
        if(parentNode == null ){
            throw new IllegalArgumentException("Parent not found");
        }
        if (parentNode.left != null) {
            throw new IllegalStateException("Left child already exists");
        }
        parentNode.left = new Node(childValue);
    }

    public void insertRight(int parentValue, int childValue){
        Node parentNode = findNode(parentValue);
        if(parentNode == null ){
            throw new IllegalArgumentException("Parent not found");
        }
        if (parentNode.right != null) {
            throw new IllegalStateException("Right child already exists");
        }
        parentNode.right = new Node(childValue);
    }

    private Node findNode(int value){

         return findNode(root, value);

    }
    public boolean contains(int value) {
        return findNode(value) != null;
    }
    private Node findNode(Node root,int value){
        if(root==null){
            return null;
        }
        if(root.data == value){
            return root;
        }
        Node leftChild = findNode(root.left,value);
        if(leftChild != null){
            return leftChild;
        }
        Node rightChild = findNode(root.right,value);
        if(rightChild != null){
            return rightChild;
        }
        return null;
    }
    public List<Integer> preorder(){
        Node node = root;
        List<Integer> result = new ArrayList<>();
        preorder(node,result);
        return result;
    }
    private void preorder(Node node, List<Integer> result){
        if(node == null){
            return;
        }
        result.add(node.data);
        preorder(node.left,result);
        preorder(node.right,result);
    }
    public List<Integer> inorder(){
        Node node = root;
        List<Integer> result = new ArrayList<>();
        inorder(node,result);
        return result;
    }
    private void inorder(Node node, List<Integer> result){
        if(node == null){
            return;
        }

        inorder(node.left,result);
        result.add(node.data);
        inorder(node.right,result);
    }

    public List<Integer> postorder(){
        Node node = root;
        List<Integer> result = new ArrayList<>();
        postorder(node,result);
        return result;
    }
    private void postorder(Node node, List<Integer> result){
        if(node == null){
            return;
        }

        postorder(node.left,result);
        postorder(node.right,result);
        result.add(node.data);

    }
    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<Node> queue = new ArrayDeque<>();
        Node current = root;
        queue.add(current);
        while(!queue.isEmpty()){
            current = queue.poll();
            result.add(current.data);
            if(current.left != null){
                queue.add(current.left);
            }
            if(current.right != null){
                queue.add(current.right);
            }
        }
       return result;
    }
    public int height(){
        Node node = root;
        return height(node);
    }
    private int height(Node node){
        if(node == null){
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
    public int count(){
        Node node = root;
        return count(node);
    }
    private int count(Node node){
        if(node == null){
            return 0;
        }
        return 1+ count(node.left) + count(node.right);
    }
    public int leafCount(){
        Node node = root;
        return leafCount(node);

    }
    private int leafCount(Node node){
        if(node == null){
            return 0;
        }
         if(node.left == null && node.right == null){
            return 1;
         }
        return leafCount(node.left)+leafCount(node.right);

    }
    public int internalCount(){
        Node node = root;
        return internalCount(node);

    }
    private int internalCount(Node node){
        if(node == null){
            return 0;
        }
        if(node.left == null && node.right == null){
            return 0;
        }
        return 1+internalCount(node.left)+internalCount(node.right);

    }
    public int max(){
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        Node node = root;
        return max(node);
    }
    private int max(Node node){
        if(node == null){
            return Integer.MIN_VALUE;
        }
        return Math.max(node.data,Math.max(max(node.left),max(node.right)));
    }

    public int min(){
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        Node node = root;
        return min(node);
    }
    private int min(Node node){
        if(node == null){
            return Integer.MAX_VALUE;
        }
        return Math.min(node.data,Math.min(min(node.left),min(node.right)));
    }
    public void deleteSubtree(int value){

        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
        if (root.data == value) {
            root = null;
            return;
        }

        Node parent = findParent(value);
        if(parent == null){
            throw new NoSuchElementException("Value not found");
        }
        if(parent.left!= null && parent.left.data == value){
            parent.left = null;
        }else {
            parent.right = null;
        }


    }
    public int getRootValue(){
        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
        return root.data;
    }
    public boolean isEmpty(){
        return root == null;
    }
    public void clear(){
        root = null;
    }
    private Node findParent(int value){
        if (root == null || root.data == value) {
            return null;
        }
        Node node = root;

        return findParent(node,value);
    }

    private Node findParent(Node current,int value){
        if(current == null){
            return null;
        }
        if(current.left !=null && current.left.data == value){
            return current;
        }
        if(current.right !=null && current.right.data == value){
            return current;
        }
        Node parent = findParent(current.left,value);
        if(parent != null){
            return parent;
        }
        return findParent(current.right,value);
    }

    private static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data) {
            this.data = data;
        }
    }
}
