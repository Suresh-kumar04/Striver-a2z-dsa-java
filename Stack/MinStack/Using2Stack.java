package Stack.MinStack;

import Stack.Implementation.Stack;

public class Using2Stack {
    Stack<Integer> st ,minSt;

     public Using2Stack(){
        st = minSt = new Stack<Integer>();
    }

    public void push(int x) {
        if(minSt.isEmpty()){
            minSt.push(x);
        }else
        minSt.push(Math.min(minSt.peek() ,x ));
        st.push(x);
    }
    
    public void pop() {
        st.pop();
        minSt.pop();  
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minSt.peek();
    }
}
