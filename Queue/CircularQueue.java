package Queue;

public class CircularQueue<T>{
    private static final int INITIAL_SIZE = 10;
    private Object queue[];
    private int head;
    private int size;

    public CircularQueue() { 
        this(INITIAL_SIZE); 
    }

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Invalid capacity");
        queue = new Object[capacity];
    }
    public void offer(T val){
        if(size == queue.length){
            resize();
        }
        queue[(head+ size) % queue.length] = val;
        size++;
    }

    public void addFirst(T val){
        if(size == queue.length) resize();
        //same as head = (head == 0) ? queue.length - 1 : head - 1;
        head = (head -1 + queue.length) % queue.length;
        queue[head] = val;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T poll(){
        if(size == 0) throw new EmptyQueueException();
        T item = (T)queue[head];
        queue[head] = null;
        head = (head+1) % queue.length;
        size--;
        return  item;
    }

    @SuppressWarnings("unchecked")
    public T removeLast(){
        if(size ==0) throw new EmptyQueueException();
        int lastIdx = (head + size-1)%queue.length;
        T item = (T)queue[lastIdx];
        queue[lastIdx] = null;
        size--;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek(){
        if(size == 0) throw new EmptyQueueException();
        return (T)queue[head];
    }

    @SuppressWarnings("unchecked")
    public T peekLast(){
        if(size == 0) throw new EmptyQueueException();
        return (T) queue[(head + size - 1) % queue.length];
    }
    
    private void resize() {
        Object[] bigger = new Object[queue.length *2];
        for (int i = 0; i < size; i++) {
            bigger[i] = queue[(i+head) % queue.length];
        }
        queue = bigger;
        head = 0;
    }
    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }
}
