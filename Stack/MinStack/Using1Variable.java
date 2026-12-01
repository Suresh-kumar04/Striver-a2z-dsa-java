package Stack.MinStack;

import Stack.Implementation.Stack;

public class Using1Variable {
     long prevMin;
    Stack<Long> st;
    public Using1Variable() {
        st = new Stack<>();
    }
    
    public void push(int x) {
      if(st.isEmpty()){
         st.push((long)x);
         prevMin = x;
    }else if(x < prevMin){
        //encode
        st.push(2L * x - prevMin);
        prevMin = x;
    }else{
        st.push((long) x);
    }
    }
    public void pop() {
        long top = st.pop();
        if(top < prevMin){
            //decode
            prevMin = 2*prevMin-top;
        }
        
    }
    
    public int top() {
        long top = st.peek();
        return (top < prevMin)?(int) prevMin : (int) top;
    }
    
    public int getMin() {
        return (int)prevMin;
    }
}
