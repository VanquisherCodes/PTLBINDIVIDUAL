package utilExceptions;

import java.util.ArrayDeque;
import java.util.EmptyStackException;

public class DequeStack<T> implements StackIntfWithExceptions<T> {

    private final ArrayDeque<T> deque;

    public DequeStack() {
        this.deque = new ArrayDeque<>();
    }

    @Override
    public void push(T o) {
        this.deque.push(o);
    }

    @Override
    public T pop() throws EmptyStackException {
        if (this.deque.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.deque.pop();
    }

    @Override
    public T peek() throws EmptyStackException {
        if (this.deque.isEmpty()) {
            throw new EmptyStackException();
        }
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
