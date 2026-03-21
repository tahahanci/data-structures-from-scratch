package com.hanci.data.array;

public class DynamicArray {

    private static final int DEFAULT_CAPACITY = 4;

    private int[] data;
    private int size;
    private int capacity;

    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }

    public DynamicArray(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Capacity must be greater than 1");
        }
        this.capacity = initialCapacity;
        this.data = new int[capacity];
        this.size = 0;
    }

    public int get(int index) {
        index = resolveIndex(index);
        return data[index];
    }

    public void set(int index, int value) {
        index = resolveIndex(index);
        data[index] = value;
    }

    public void pushBack(int value) {
        ensureCapacity();
        data[size] = value;
        size++;
    }

    public int popBack() {
        if (isEmpty()) {
            throw new IllegalStateException("Array is empty");
        }
        int value = data[size - 1];
        size--;
        shrinkIfNeeded();
        return value;
    }

    public void insertAt(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
        ensureCapacity();
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = value;
        size++;
    }

    public int removeAt(int index) {
        index = resolveIndex(index);
        int value = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        shrinkIfNeeded();
        return value;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void print() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        sb.append("] (size=").append(size).append(", capacity=")
                .append(capacity).append(")");
        System.out.println(sb);
    }

    private int resolveIndex(int index) {
        if (index < 0) {
            index += size;
        }
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
        return index;
    }

    private void ensureCapacity() {
        if (size == capacity) {
            resize(capacity * 2);
        }
    }

    private void shrinkIfNeeded() {
        if (size > 0 && size == capacity / 4 && capacity > DEFAULT_CAPACITY) {
            resize(capacity / 2);
        }
    }

    private void resize(int newCapacity) {
        int[] newData = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
        capacity = newCapacity;
    }
}
