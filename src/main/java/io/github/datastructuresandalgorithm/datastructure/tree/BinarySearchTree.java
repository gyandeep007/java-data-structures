package io.github.datastructuresandalgorithm.datastructure.tree;

import java.util.*;

public class BinarySearchTree {
    private Node root;


    public boolean insert(int value) {
        if(root == null){
            root = new Node(value);
            return true;
        }
        Node current = root;
        return insert(current,value);
    }

    private boolean insert(Node node, int value) {
     if(node.data == value){
        return false;
     }
     if(node.data > value){
         if(node.left == null){
             node.left = new Node(value);
             return true;
         }
         return insert(node.left,value);
     }else{
         if(node.right == null){
             node.right = new Node(value);
             return true;
         }
         return insert(node.right,value);
     }
    }

    public boolean search(int value){
         if(root == null){
             return false;
         }
         Node current = root;
         return search(current,value);
    }
    private boolean search(Node node, int value){
        if(node ==  null){
            return false;
        }
        if(node.data == value){
            return true;
        }
        if(node.data > value){
            return search(node.left,value);
        }else{
            return search(node.right,value);
        }
    }

    public int findMax(){
        if(root == null){
            throw new NoSuchElementException();
        }
        Node current = root;
        while(current.right != null){
            current = current.right;
        }
        return current.data;
    }

   public int findMin(){
        if(root == null){
            throw new NoSuchElementException("Tree is empty");
        }
        Node current = root;
        return findMin(current);
   }
   private int findMin(Node node){
        if(node.left == null){
            return node.data;
        }
        return findMin(node.left);
   }

   public void  delete(int value){

        root= delete(root,value);
   }

   private Node delete(Node node, int value){
        if(node == null){
           throw  new NoSuchElementException("value not found");
        }
        if(node.data > value){
            node.left = delete(node.left,value);
        }else if(node.data < value){
            node.right = delete(node.right,value);
        }else {
            if(node.left == null){
                node = node.right;
            }else if(node.right == null){
                node = node.left;
            }else{
                node.data = getPredecessor(node.left).data;
                node.left = delete(node.left,node.data);
            }
        }
        return node;
   }

    private Node getPredecessor(Node left) {
      while (left.right != null) {
          left = left.right;
      }
      return left;
    }

    private Node findNode(int value){


        Node current = root;
        while(current != null){
            if(current.data ==  value){
                return current;
            }else if(current.data > value){
                current = current.left;
            }else{
                current = current.right;
            }

        }
        return null;
   }

    private Node findParentNode(int value) {
        Node current = root;
        Node parent = null;

        while (current != null) {
            if (current.data == value) {
                return parent;
            }

            parent = current;

            if (value < current.data) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public List<Integer> inorderTraversal() {
        List<Integer> result = new ArrayList<>();
        inorderTraversal(root, result);
        return result;
    }

    private void inorderTraversal(Node root, List<Integer> result) {
        if(root == null){
            return;
        }
        inorderTraversal(root.left, result);
        result.add(root.data);
        inorderTraversal(root.right, result);
    }

    public List<Integer> preorderTraversal() {
        List<Integer> result = new ArrayList<>();
        preorderTraversal(root, result);
        return result;
    }

    private void preorderTraversal(Node root, List<Integer> result) {
        if(root == null){
            return;
        }
        result.add(root.data);

        preorderTraversal(root.left, result);
        preorderTraversal(root.right, result);
    }

    public List<Integer> postorderTraversal() {
        List<Integer> result = new ArrayList<>();
        postorderTraversal(root, result);
        return result;
    }

    private void postorderTraversal(Node root, List<Integer> result) {
        if(root == null){
            return;
        }
       postorderTraversal(root.left, result);
        postorderTraversal(root.right, result);
        result.add(root.data);


    }

    public List<Integer> levelOrderTraversal() {
        List<Integer> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        Node current = root;
        Queue<Node> queue = new ArrayDeque<>();
       queue.offer(current);
       while(!queue.isEmpty()){
           current = queue.poll();
           result.add(current.data);
           if(current.left != null){
               queue.offer(current.left);
           }
           if(current.right != null){
               queue.offer(current.right);
           }
       }

        return result;
    }
    public boolean isEmpty() {
        return root == null;
    }
    public void clear() {
        root = null;
    }


    private static class Node {
        private int data;
        private Node left;
        private Node right;
        private Node(int data) {
            this.data = data;
        }
    }
}
