package io.github.datastructuresandalgorithm.datastructure.linkedlist;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedList implements Iterable<Integer>{

    private Node head;
    private Node tail;
    private int count;
    private int modCount;
    public DoublyLinkedList(){
        head = null;
        tail = null;
        count =0;
        modCount = 0;
    }

    public void addFirst(int value){
        Node node = new Node(value);
        if(isEmpty()){
            head = tail = node;
        }else{
            node.next = head;
            head.prev=node;
            head=node;
        }
        count++;
        modCount++;
    }
    public int getFirst(){
        if(isEmpty()){
            throw new IllegalStateException("List is empty");
        }
        return head.data;
    }
    public void addLast(int value){
        Node node = new Node(value);
        if(isEmpty()){
            head = tail = node;
        }else {
            node.prev = tail;
            tail.next = node;
            tail=node;
        }
        count++;
        modCount++;
    }
    public int getLast(){
        if(isEmpty()){
            throw new IllegalStateException("List is empty");
        }
        return tail.data;
    }
    public int removeFirst(){
        if(isEmpty()){
            throw new IllegalStateException("List is empty");
        }
        Node node = head;
        if(head == tail){
            head=tail=null;
        }else{
            head = head.next;
            head.prev = null;
        }
        node.next =null;
        count--;
        modCount++;
        return node.data;
    }
    public int removeLast(){
        if(isEmpty()){
            throw new IllegalStateException("List is empty");
        }
        Node node = tail;
        if(tail == head){
            head=tail=null;
        }else{
            tail = tail.prev;
            tail.next = null;
        }
        node.prev = null;
        node.next = null;
        count--;
        modCount++;
        return node.data;
    }

    public int get(int index){
       return getNode(index).data;

    }
    private Node getNode(int index){
        if(!isValidIndex(index)){
            throw  new IndexOutOfBoundsException("Index out of bounds");
        }

        if(index<=count/2){//forward traversing
            int i=0;
            Node node = head;
            while (i<index){
                node = node.next;
                i++;
            }
            return node;
        }else{//backward traversing
            int i=count-1;
            Node node = tail;
            while (i>index){
                node=node.prev;
                i--;
            }
            return node;
        }

    }
    public void insert(int index,int value){

        if(!isValidInsertIndex(index)){
            throw  new IndexOutOfBoundsException("Index out of bounds");
        }
        if(index==0){
            addFirst(value);return;
        }
        if(index==count){
            addLast(value);return;
        }
        Node current = getNode(index);
        Node newNode = new Node(value);
        newNode.prev=current.prev;
        newNode.next=current;
        current.prev.next=newNode;
        current.prev=newNode;
        count++;
        modCount++;
    }

    public int remove(int index){
        if(!isValidIndex(index)){
            throw new IndexOutOfBoundsException("Index out of bounds");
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
        modCount++;
        return current.data;
    }

   public int search(int value){

        Node current = head;
        int i=0;
        while(current!=null && current.data != value){
            current=current.next;
            i++;
        }
        return current!=null?i:-1;
   }

    public boolean contains(int value) {
        return search(value)!=-1;
    }

    public void clear(){
        if (isEmpty()) {
            return;
        }
        head=null;
        tail=null;
        count=0;
        modCount++;
    }

    public void printForward() {
        System.out.print("Forward: ");
        Node current = head;
        while(current!=null){
            System.out.print(current.data+"-->");
            current = current.next;
        }
        System.out.print("null");
    }
    public void printBackward() {
        System.out.print("Backward: ");
        Node current = tail;
        while(current!=null){
            System.out.print(current.data+"-->");
            current = current.prev;
        }
        System.out.print("null");
    }
    public void set(int index, int value) {
        Node node = getNode(index);
        node.data = value;
    }



    private boolean isValidInsertIndex(int index){
        return index>=0 && index<=count;
    }

    private boolean isValidIndex(int index){
        return index>=0 && index<count;
    }

    public int size(){
        return count;
    }
    public boolean isEmpty(){
        return head == null;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
          private   Node current = head;
            private int expectedModCount = modCount;

            private Node lastReturned = null;
            private void checkForComodification() {
                if (modCount != expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
            @Override
            public boolean hasNext() {
                checkForComodification();
                return current != null;
            }

            @Override
            public Integer next() {
                checkForComodification();
               if(!hasNext()){
                   throw new NoSuchElementException();
               }
               Integer value = current.data;
               lastReturned = current;
               current = current.next;
               return value;
            }
            @Override
            public void remove() {
                checkForComodification();

                if (lastReturned == null) {
                    throw new IllegalStateException();
                }

                Node node = lastReturned;

                if (node.prev == null) {
                    head = node.next;
                } else {
                    node.prev.next = node.next;
                }

                if (node.next == null) {
                    tail = node.prev;
                } else {
                    node.next.prev = node.prev;
                }

                node.prev = null;
                node.next = null;

                count--;
                modCount++;
                expectedModCount++;

                lastReturned = null;
            }
        };
    }

    private static class Node{
        private int data;
        private Node prev;
        private Node next;

        private Node(int data){
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
}
