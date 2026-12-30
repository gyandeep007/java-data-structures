package io.github.datastructuresandalgorithm.datastructure.heap;

public class MaxHeap extends AbstractHeap {
    public MaxHeap() {
        super();
    }

    public MaxHeap(int capacity) {
        super(capacity);
    }

    @Override
    protected boolean shouldSwap(int parent, int child) {
        return parent<child;
    }
}
