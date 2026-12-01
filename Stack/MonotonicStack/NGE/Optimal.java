package Stack.MonotonicStack.NGE;

import Stack.Implementation.Stack;

public class Optimal {
      public int[] nextLargerElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] res = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
           while(!st.isEmpty() && st.peek() <= arr[i]){
                st.pop();
           }
           if(st.isEmpty()){
                res[i] = -1;
           }
           else{
                res[i] =st.peek();
           }

                st.push(arr[i]);
        }
        return res;
    }
}
