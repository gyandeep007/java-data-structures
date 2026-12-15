package io.github.datastructuresandalgorithm.datastructure.stack;

import io.github.datastructuresandalgorithm.datastructure.array.DynamicArray;

import java.util.NoSuchElementException;

public class ArrayStack implements Stack {
    private static final int DEFAULT_CAPACITY = 10;

    private final DynamicArray elements;

    public ArrayStack() {
        elements = new DynamicArray(DEFAULT_CAPACITY);
    }

    public ArrayStack(int initialCapacity) {
        elements = new DynamicArray(initialCapacity);
    }

    @Override
    public void push(int value) {
        elements.add(value);
    }

    @Override
    public int pop() {
        if(elements.isEmpty()){
            throw new NoSuchElementException("Stack is empty");
        }
        int removed = elements.get(elements.size() - 1);
        elements.remove(elements.size() - 1);
        return removed;
    }

    @Override
    public int peek() {
        if(elements.isEmpty()){
            throw new NoSuchElementException("Stack is empty");
        }
        return elements.get(elements.size() - 1);
    }

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public int size() {
        return elements.size();
    }


}
