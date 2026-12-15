package io.github.datastructuresandalgorithm.datastructure.stack;

public interface Stack {
    void push(int value);

    int pop();

    int peek();

    boolean isEmpty();

    int size();
}
