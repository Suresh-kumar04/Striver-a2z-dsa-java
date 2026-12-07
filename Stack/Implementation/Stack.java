package Stack.Implementation;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

public class Stack<T> implements Iterable<T> {
    private Object[] data;
    private static final int INITIAL_SIZE = 10;
    private int size;
    private int modCount;

    public Stack() {
        this(INITIAL_SIZE);
    }

    public Stack(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Invalid capacity");
        this.data = new Object[capacity];
    }

    public boolean push(T val) {
        if (size == data.length) {
            resize();
        }
        data[size++] = val;
        modCount++;
        return true;
    }
    public void clear(){
        this.data = new Object[INITIAL_SIZE];
        size =0;
        modCount++;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0)
            throw new EmptyStackException();
        T item = (T) data[--size];
        data[size] = null;
        modCount++;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (size == 0)
            throw new EmptyStackException();
        return (T) data[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void resize() {
        Object[] newcopy = Arrays.copyOf(data, data.length * 2);
        data = newcopy;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int i = size - 1;
            private final int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                if(modCount != expectedModCount) throw new ConcurrentModificationException();
                return i >= 0;
            }

            @SuppressWarnings("unchecked")
            @Override
            public T next() {
                if(modCount != expectedModCount) throw new ConcurrentModificationException();
                if (i < 0)
                    throw new NoSuchElementException();
                return (T) data[i--];
            }

        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[","]");
        for(T item  : this){ //calls this.iterator once
            sj.add(String.valueOf(item));
        }
        return sj.toString();
    }

}
