package io.github.datastructuresandalgorithm.datastructure.heap;

public abstract class AbstractHeap {

    protected int[] elements;
    protected int size;
    private static final int DEFAULT_CAPACITY = 11;

    protected AbstractHeap() {
        this(DEFAULT_CAPACITY);
    }

    protected AbstractHeap(int capacity) {
       if(capacity<0){
           throw new IllegalArgumentException("Illegal Capacity");
       }
       this.elements  = new int[capacity];
       this.size    = 0;
    }

    public void offer(int value) {
        ensureCapacity();
        elements[size] = value;
        size++;
        heapifyUp(size-1);

    }

    protected void heapifyUp(int index) {
        while (index > 0){
            int parentIndex = parentIndex(index);
            if(!shouldSwap(elements[parentIndex], elements[index])){
                return;
            }
            swap(parentIndex,index);
            index = parentIndex;
        }
    }


   protected void swap(int index1, int index2) {
        int temp = elements[index1];
        elements[index1] = elements[index2];
        elements[index2] = temp;
   }
    protected int getElement(int index) {
        return elements[index];
    }
    public Integer peek() {
        return isEmpty() ? null : elements[0];
    }

    public Integer poll() {
        if (isEmpty()){
            return null;
        }
        int temp = elements[0];
        size--;
        if (size > 0) {
            elements[0] = elements[size];
            heapifyDown(0);
        }


        return temp;
    }
    protected void heapifyDown(int index) {
      while (true){
            int leftChildIndex = leftChildIndex(index);
            int rightChildIndex = rightChildIndex(index);
            if(!isValidIndex(leftChildIndex)){
                return;
            }
            int selectedIndex = leftChildIndex;
            if(isValidIndex(rightChildIndex) && shouldSwap(elements[leftChildIndex], elements[rightChildIndex])){
                selectedIndex = rightChildIndex;
            }
            if(!shouldSwap(elements[index], elements[selectedIndex])){
                return;
            }
            swap(selectedIndex,index);
            index = selectedIndex;
      }

    }
    public boolean contains(int value){
        return getIndex(value) != -1;
    }
    public int getIndex(int value) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == value) {
                return i;
            }
        }

        return -1;
    }
    protected void fixHeapAfterRemoval(int index) {
        if (index > 0) {
            int parent = parentIndex(index);

            if (shouldSwap(elements[parent], elements[index])) {
                heapifyUp(index);
                return;
            }
        }

        heapifyDown(index);
    }
    public boolean remove(int value) {
        // 1. Find the element's index.
         int index = getIndex(value);
        // 2. Return false if it doesn't exist.
        if(index == -1){
            return false;
        }
        // 3. Replace it with the last element.
        elements[index] = elements[size-1];
        // 4. Decrease size.
        size--;
        // 5. Restore heap order if necessary.
        if (index < size) {
            fixHeapAfterRemoval(index);
        }
        // 6. Return true.
        return true;
    }

    protected int parentIndex(int index) {
        return (index - 1) / 2;
    }

    protected int leftChildIndex(int index) {
        return 2 * index + 1;
    }

    protected int rightChildIndex(int index) {
        return 2 * index + 2;
    }

    protected boolean isValidIndex(int index) {
        return index >= 0 && index < size;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
    }

    protected void ensureCapacity() {
       if(!isFull()){
           return;
       }
       int capacity = elements.length;
       if(capacity==0){
           capacity = 1;
       }else{
           capacity *= 2;
       }
       int[] newElements = new int[capacity];
       System.arraycopy(elements, 0, newElements, 0, size);
       this.elements = newElements;
    }

    protected boolean isFull() {
        return size == elements.length;
    }

    protected abstract boolean shouldSwap(int parent, int child);
}
