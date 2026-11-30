package Queue;

import Stack.Implementation.Stack;

public class QueueUsingStack {
    private Stack<Integer> st1 , st2;

    public QueueUsingStack(){
        this.st1 = new Stack<Integer>();
        this.st2= new Stack<Integer>();    
    }
    
    public void push(int x) {
        st1.push(x);
    }
    
    public int pop() {
        peek();
        return st2.pop();
    }
    
    public int peek() {
        if(st2.isEmpty()){
            while(!st1.isEmpty()){
                st2.push(st1.pop());
            }
        }
        return st2.peek();
    }
    
    public boolean empty() {
        return st1.isEmpty() && st2.isEmpty();
    }
}
