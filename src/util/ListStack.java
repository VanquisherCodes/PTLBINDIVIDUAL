package util;

import java.util.ArrayList;

public class ListStack<T> implements StackIntf<T> {

    private final ArrayList<T> list;

    public ListStack() {
        this.list = new ArrayList<>();
    }

    @Override
    public void push(T o) {
        this.list.add(o);
    }

    @Override
    public T pop() {
        if (this.list.isEmpty()) {
            return null;
        }
        return this.list.remove(this.list.size() - 1);
    }

    @Override
    public T peek() {
        if (this.list.isEmpty()) {
            return null;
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
