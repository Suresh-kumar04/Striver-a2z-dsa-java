package Stack.MonotonicStack.OnlineStockSpan;

import Stack.Implementation.Stack;

public class Optimal {
     Stack<int[]> st = new Stack<>();
    public Optimal() {
        this.st = new Stack<>();
    }
    
    public int next(int price) {
        int span =1;
        while(!st.isEmpty() && st.peek()[0] <= price){
            span+= st.peek()[1];
            st.pop();
     }
        st.push(new int[]{price , span});
        return span;
    }

}
