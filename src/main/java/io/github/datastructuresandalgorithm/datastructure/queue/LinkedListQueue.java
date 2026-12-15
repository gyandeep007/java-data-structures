package io.github.datastructuresandalgorithm.datastructure.queue;

import java.util.NoSuchElementException;

public class LinkedListQueue implements Queue {
    private Node front;
    private Node rear;
    private int size;
    @Override
    public void enqueue(int value) {
        Node node = new Node(value);
        if(isEmpty()){
            front=rear=node;
        }else {
            rear.next = node;
            rear=node;
        }
        size++;
    }

    @Override
    public int dequeue() {
       if(isEmpty()){
           throw new NoSuchElementException("Queue is empty");
       }
       Node  node=front;
       front=front.next;
       node.next=null;
       size--;
       if(front==null){
           rear=null;
       }
       return node.data;
    }

    @Override
    public int peek() {
        if(isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }
        return front.data;
    }

    @Override
    public boolean isEmpty() {
        return size==0;
    }

    @Override
    public int size() {
        return size;
    }




    private static class Node {
        int data;
        Node next;
        private Node(int data) {
            this.data = data;
        }
    }
}
