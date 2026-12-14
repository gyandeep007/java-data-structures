package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import java.util.NoSuchElementException;

public class CircularDoublyLinkedList {


    private Node head;
    private Node tail;
    private int count;

    public CircularDoublyLinkedList() {
       head = null;
       tail = null;
       count = 0;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        if(isEmpty()){
            head = tail = newNode;
            tail.next = head;
            head.prev = tail;
        }else {
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        }
        count++;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);
        if(isEmpty()){
            head = tail = newNode;
            tail.next = head;
            head.prev = tail;
        }else {
           newNode.next = tail.next;
           newNode.prev = tail;
           tail.next = newNode;
           head.prev = newNode;
           tail = newNode;
        }
        count++;
    }
    public void printForward() {
        Node current = head;
        System.out.print("Forward:");
        for(int i = 0; i < count; i++) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
    public void printBackward() {
        Node current = tail;
        System.out.print("Backward:");
        for(int i = 0; i < count; i++) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
    }

    public Node getNode(int index) {
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException();
        }
        if(index<count/2){
            Node current = head;
            for(int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        }else{
            Node current = tail;
            for(int i = count-1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
    }

    public int get(int index) {
       return getNode(index).data;
    }

    public void set(int index, int value) {
        Node current = getNode(index);
        current.data = value;
    }
    public void insert(int index, int value) {
       if(!isValidInsertIndex(index)){
           throw new IndexOutOfBoundsException();
       }


        if(index==0){
            addFirst(value);
            return;
        }
        if(index==count){
            addLast(value);
            return;
        }
        Node newNode = new Node(value);
        Node current = getNode(index);
        newNode.prev=current.prev;
        current.prev.next=newNode;
        current.prev=newNode;
        newNode.next=current;
        count++;
    }

    public int removeFirst(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        Node removed=head;
        if(count==1){

            head = tail = null;
        }else {

            head = head.next;
            tail.next = head;
            head.prev = tail;
        }
        removed.next = null;
        removed.prev = null;
        count--;
        return removed.data;
    }

    public int removeLast(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        Node removed=tail;
        if(count==1){
            head = tail = null;
        }else {
            tail = tail.prev;
            tail.next=head;
            head.prev = tail;
        }
        removed.prev = null;
        removed.next = null;
        count--;
        return removed.data;

    }
    public int remove(int index){
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException();
        }
        if(index==0){
            return removeFirst();
        }
        if(index==count-1){
            return removeLast();
        }
        Node current = getNode(index);
        current.prev.next = current.next;
        current.next.prev = current.prev;
        current.prev=null;
        current.next=null;
        count--;
        return current.data;
    }
    public int search(int value) {
        if(isEmpty()){
            return -1;
        }
        Node current = head;
        for(int i = 0; i < count; i++) {
            if(current.data == value){
                return i;
            }
            current = current.next;
        }
        return -1;
    }

    public boolean contains(int value) {
        return search(value) != -1;
    }
    public void clear() {
        head = null;
        tail = null;
        count = 0;
    }

    public int getFirst(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return head.data;

    }
    public int getLast(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return tail.data;
    }

    public int size() {
        return count;// Your implementation
    }

    public boolean isEmpty() {
        return count==0;// Your implementation
    }
    public boolean isValidIndex(int index){
        return index>= 0 && index<count;
    }
    public boolean isValidInsertIndex(int index){
        return index>= 0 && index<=count;
    }


    private static class Node {
        private int data;
        private Node next;
        private Node prev;

        private Node(int data) {
            this.data = data;
        }
    }
}
