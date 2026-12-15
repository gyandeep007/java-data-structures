package io.github.datastructuresandalgorithm.datastructure.queue;

import java.util.NoSuchElementException;

public class ArrayQueue implements Queue {
    @Override
    public int dequeue() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        int removed = elements[front];
        front = (front + 1)% elements.length;
        size--;
        return removed;
    }

    @Override
    public int peek() {
        if(isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return elements[front];
    }

    @Override
    public int size() {
        return size;
    }

    private  int[] elements;
   private int front;
   private int rear;
   private int size;
   private static final int DEFAULT_CAPACITY = 10;
   public ArrayQueue() {
      this(DEFAULT_CAPACITY);
   }

     public ArrayQueue(int capacity) {
       if(capacity < 0) {
           throw new IllegalArgumentException("Illegal Capacity: " + capacity);
       }
       elements = new int[capacity];
       front = 0;
       rear = 0;
       size = 0;
     }

     @Override
     public void enqueue(int element) {
        if(isFull()){
            grow();
        }
        elements[rear] = element;
        rear = (rear + 1) % elements.length;
        size++;
     }
     private void grow() {
       int capacity = elements.length==0?1:elements.length*2;
       int[] newElements = new int[capacity];
        for (int i=0;i<size;i++){
            newElements[i] = elements[(front+i)%elements.length];
        }
       elements=newElements;
        front=0;
        rear=size;
     }
     private boolean isFull() {
       return size == elements.length;
     }

     @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
