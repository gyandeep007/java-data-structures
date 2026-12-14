package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import java.util.NoSuchElementException;

public class CircularSinglyLinkedList {

    private Node tail;
    private int count;

    public CircularSinglyLinkedList() {
        tail = null;
        count = 0;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        if(isEmpty()){
            tail = newNode;
            tail.next = tail;
        } else{
            newNode.next = tail.next;
            tail.next = newNode;
        }
       count++;
    }
    public int getFirst() {
        if(isEmpty()){
            throw new NoSuchElementException("List is empty");
        }
        return tail.next.data;
    }
    public void addLast(int value) {
        Node newNode = new Node(value);
       if(isEmpty()){
           tail = newNode;
           tail.next = tail;
       }else{
           newNode.next = tail.next;
           tail.next = newNode;
           tail = newNode;
       }
       count++;
    }
    public int getLast() {
        if(isEmpty()){
            throw new NoSuchElementException("List is empty");
        }
        return tail.data;
    }
    public void printList() {
        if (isEmpty()) {
            return;
        }
       Node current = tail.next;
        for(int i=0;i<count;i++){
            System.out.print(current.data);
            if(i<count-1){
                System.out.print("-->");
            }
            current = current.next;
       }

    }
    public int get(int index) {
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + count);
        }
        Node current = tail.next;
        int i = 0;
        while(i<index){
            current = current.next;
            i++;
        }
        return current.data;
    }
    public void insert(int index, int value) {
        if(!isValidInsertIndex(index)){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + count);
        }
        if(index==0){
            addFirst(value);
            return;
        }
        if(index==count){
            addLast(value);
            return;
        }
        Node current = tail.next;
        int i = 0;
        while(i<index-1){
            current = current.next;
            i++;
        }
        Node newNode = new Node(value);
        newNode.next = current.next;
        current.next = newNode;
        count++;
    }

    public void set(int index,int value){
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + count);
        }
        int i=0;
        Node current = tail.next;
        while(i<index){
            current = current.next;
            i++;
        }
        current.data = value;
    }
    public int removeFirst(){
        if(isEmpty()){
            throw new NoSuchElementException("List is empty");
        }
        int ans;
        if(count==1){
           ans = tail.data;
          tail = null;
        }else{
            Node current = tail.next;
            ans = current.data;
            tail.next = current.next;
        }
        count--;
        return ans;
    }

    public int removeLast(){
        if(isEmpty()){
            throw new NoSuchElementException("List is empty");
        }
        int ans;
        if(count==1){
            ans = tail.data;
            tail = null;
        }else {
            Node current = tail.next;
            while (current.next != tail){
                current = current.next;
            }
            ans = tail.data;
            current.next = tail.next;
            tail = current;

        }
        count--;
        return ans;
    }
    public int remove(int index){
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + count);
        }
        if(index==0){
            return removeFirst();
        }
        if(index==count-1){
            return removeLast();
        }
        Node current = tail.next;
        int i = 0;
        while(i<index-1){
            current = current.next;
            i++;
        }
       Node removed = current.next;
        current.next = removed.next;
        count--;
        return removed.data;
    }

    public int search(int value){
        if(isEmpty()){
            return -1;
        }
        Node current = tail.next;
        int i = 0;
        while(i<count ){
           if(current.data == value){
               return i;
           }
           current = current.next;
           i++;
        }
        return -1;
    }
    public boolean contains(int value) {
        return search(value) != -1;
    }
    public void clear() {
        tail = null;
        count = 0;
    }

    private boolean isValidInsertIndex(int index) {
        return index >= 0 && index <= count;
    }

    private boolean isValidIndex(int index) {
        return index>=0 && index<count;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private static class Node {
        private int data;
        private Node next;

        private Node(int data) {
            this.data = data;
        }
    }
}