package Stack;

import Queue.CircularQueue;

public class StackUsingQueue {
    private CircularQueue<Integer> cq ;

    StackUsingQueue(){
        this.cq= new CircularQueue<>();
    }

     public void push(int x) {
       cq.offer(x);
       for (int i = 1; i < cq.size(); i++) {
            cq.offer(cq.poll());
       }
    }
    
    public int pop() {
        return cq.poll();
    }
    
    public int top() {
        return cq.peek();
    }
    
    public boolean isEmpty() {
        return cq.isEmpty();
    }
}
