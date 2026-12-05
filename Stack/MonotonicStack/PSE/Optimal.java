package Stack.MonotonicStack.PSE;

import Stack.Implementation.Stack;

public class Optimal {
    //previous smaller element
     public int[] previousSmallerElements(int[] arr) {
        int[] pse = new int[arr.length];
        Stack <Integer> st  = new Stack<Integer>();
        for (int i = 0; i < pse.length; i++) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) pse[i] = -1;
            else
            pse[i] = st.peek();
            st.push(arr[i]);
        }
        return pse;
    }
}
