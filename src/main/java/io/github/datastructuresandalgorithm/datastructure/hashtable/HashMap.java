package io.github.datastructuresandalgorithm.datastructure.hashtable;

import java.util.NoSuchElementException;

public class HashMap {
    private Node[] buckets;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    public HashMap(int capacity) {
        if(capacity <0) {
            throw new IllegalArgumentException("Illegal Capacity");
        }
        buckets = new Node[capacity];
        size = 0;
    }

    private int getBucketIndex(int key,int capacity) {
        return Math.floorMod(key, capacity);
    }

    public String put(int key, String value) {
        if(buckets.length==0 ){
            resize();
        }
        int bucketIndex = getBucketIndex(key,buckets.length);
        Node current = buckets[bucketIndex];
        while(current != null) {
            if(current.key == key) {
                String previousValue = current.value;
                current.value=value;
                return previousValue;
            }
            current=current.next;
        }
        if( getCurrentLoadFactor()>LOAD_FACTOR){
            resize();
        }
        bucketIndex = getBucketIndex(key,buckets.length);
        Node newNode = new Node(key, value);
        newNode.next = buckets[bucketIndex];
        buckets[bucketIndex] = newNode;
        size++;
        return null;
    }

    private double getCurrentLoadFactor() {
        return (double) (size + 1) /buckets.length;
    }

    public String get(int key) {
        if(buckets.length==0){
            return  null;
        }
        int bucketIndex = getBucketIndex(key,buckets.length);
        Node current = buckets[bucketIndex];
        while(current != null) {
            if(current.key == key) {
                return current.value;
            }
            current=current.next;
        }
        return null;
    }

    public boolean containsKey(int key) {
        if(buckets.length==0){
            return  false;
        }
        int bucketIndex = getBucketIndex(key,buckets.length);
        Node current = buckets[bucketIndex];
        while(current != null) {
            if(current.key == key) {
                return true;
            }
            current=current.next;
        }
        return false;

    }

    public String remove(int key) {
        if(buckets.length==0){
            return null ;
        }
        int bucketIndex = getBucketIndex(key,buckets.length);
        Node current = buckets[bucketIndex];
        Node prev = null;
        while(current != null) {
            if(current.key == key) {
                break;
            }
            prev = current;
            current=current.next;
        }
        if(current==null) {
            return null;
        }
        if(prev == null) {
            buckets[bucketIndex] = current.next;
        }else {
            prev.next=current.next;
        }
        current.next=null;
        size--;
       return current.value;
    }

    private void resize(){
        int capacity = buckets.length;
        capacity = capacity==0?2:2*capacity;
        Node[] newBuckets = new Node[capacity];
        for(int i=0; i<buckets.length; i++) {
            Node current = buckets[i];
            while (current != null) {
               int newIndex = getBucketIndex(current.key,capacity);
               Node newNode = new Node(current.key, current.value);
               newNode.next = newBuckets[newIndex];
               newBuckets[newIndex] = newNode;
               current=current.next;
            }
        }
        buckets = newBuckets;
    }
    public int capacity() {
        return buckets.length;
    }

    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public void clear() {
        buckets = new Node[buckets.length];
        size = 0;
    }


    private static class  Node {
      private   int key;
      private   String value;
      private   Node next;
        private Node(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }
}
