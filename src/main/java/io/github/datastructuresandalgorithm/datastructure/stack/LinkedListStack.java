package io.github.datastructuresandalgorithm.datastructure.stack;

import java.util.NoSuchElementException;

public class LinkedListStack implements Stack {
    private Node top;
    private int size;

    @Override
    public void push(int value) {
        Node node = new Node(value);
        node.next = top;
        top = node;
        size++;
    }

    @Override
    public int pop() {
        if(isEmpty()){
            throw new NoSuchElementException("Stack is empty");
        }
        Node removedNode = top;
        top = top.next;
        size--;
       return removedNode.data;
    }

    @Override
    public int peek() {
       if(isEmpty()){
           throw new NoSuchElementException("Stack is empty");
       }
       return top.data;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }



    private static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }
}
