package Stack.MonotonicStack.NSE;

import Stack.Implementation.Stack;

public class Optimal {
    public int[] nextSmallerElements(int[] arr) {
        int[] nse = new int[arr.length];
        Stack<Integer> st = new Stack<Integer>();

        for(int i= arr.length-1; i >=0 ; i--){
            while(!st.isEmpty() && st.peek() >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()) nse[i] = -1;
            else nse[i] = st.peek();
            st.push(arr[i]);
        }
        return nse;
    }
}
