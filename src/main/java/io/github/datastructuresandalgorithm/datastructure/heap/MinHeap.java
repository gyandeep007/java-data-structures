package io.github.datastructuresandalgorithm.datastructure.heap;

public class MinHeap extends AbstractHeap {

    public MinHeap() {
        super();
    }

    public MinHeap(int capacity) {
        super(capacity);
    }

    @Override
    protected boolean shouldSwap(int parent, int child) {
        return parent > child;
    }
}
