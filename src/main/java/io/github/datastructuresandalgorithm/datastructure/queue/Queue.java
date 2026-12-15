package io.github.datastructuresandalgorithm.datastructure.queue;

public interface Queue {

    void enqueue(int value);

    int dequeue();

    int peek();

    boolean isEmpty();

    int size();
}
