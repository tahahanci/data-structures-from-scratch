package com.hanci.data.stack;

import java.util.Stack;

public class MinStack {

    private Stack<Integer> elements;
    private Stack<Integer> minimumElements;

    public MinStack() {
        elements = new Stack<>();
        minimumElements = new Stack<>();
    }

    public void push(int val) {
        elements.push(val);
        if (minimumElements.isEmpty() || val <= minimumElements.peek()) {
            minimumElements.push(val);
        }
    }

    public void pop() {
        if (elements.isEmpty()) return;
        int top = elements.pop();
        if (top == minimumElements.peek()) {
            minimumElements.pop();
        }
    }

    public int top() {
        return elements.peek();
    }

    public int getMin() {
        return minimumElements.peek();
    }
}
