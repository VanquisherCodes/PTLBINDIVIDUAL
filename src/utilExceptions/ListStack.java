package utilExceptions;

import java.util.ArrayList;
import java.util.EmptyStackException;

public class ListStack<T> implements StackIntfWithExceptions<T> {

    private final ArrayList<T> list;

    public ListStack() {
        this.list = new ArrayList<>();
    }

    @Override
    public void push(T o) {
        this.list.add(o);
    }

    @Override
    public T pop() throws EmptyStackException {
        if (this.list.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.remove(this.list.size() - 1);
    }

    @Override
    public T peek() throws EmptyStackException {
        if (this.list.isEmpty()) {
            throw new EmptyStackException();
        }
        return this.list.get(this.list.size() - 1);
    }

    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    @Override
    public void clear() {
        this.list.clear();
    }
}
