package Queue;

import java.util.Arrays;

public class Queue<T> {
    private static final int INITIAL_SIZE =10;
    private Object[] queue;
    private int size;

    public Queue(){
        this(INITIAL_SIZE);
    }

    public Queue(int capacity){
        if(capacity<=0) throw new IllegalArgumentException("Invalid capacity");
        queue = new Object[capacity];
    }

    public void offer(T val){
        if(size == queue.length){
            resize();
        }
        queue[size++] = val;
    }

    @SuppressWarnings("unchecked")
    public T poll(){
        if(size ==0) throw new EmptyQueueException();
        T item = (T)queue[0];
        //shift to left (O(n))
        for (int i = 1; i < size; i++) {
            queue[i-1] = queue[i];
        }
        queue[--size] = null;
        return item;
    }

    private void resize() {
       queue = Arrays.copyOf(queue, queue.length*2);
    }
    
    @SuppressWarnings("unchecked")
    public T peek(){
        if(size ==0) throw new EmptyQueueException();
        return (T)queue[0];
    }
    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }
}
