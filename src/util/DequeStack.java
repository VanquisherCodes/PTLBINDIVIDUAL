package util;

import java.util.ArrayDeque;

public class DequeStack<T> implements StackIntf<T> {

    private final ArrayDeque<T> deque;

    public DequeStack() {
        this.deque = new ArrayDeque<>();
    }

    @Override
    public void push(T o) {
        this.deque.push(o);
    }

    @Override
    public T pop() {
        if (this.deque.isEmpty()) {
            return null;
        }
        return this.deque.pop();
    }

    @Override
    public T peek() {
        return this.deque.peek();
    }

    @Override
    public boolean isEmpty() {
        return this.deque.isEmpty();
    }

    @Override
    public void clear() {
        this.deque.clear();
    }

}
