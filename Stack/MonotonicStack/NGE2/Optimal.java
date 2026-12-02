package Stack.MonotonicStack.NGE2;

import Stack.Implementation.Stack;

public class Optimal {
     public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<Integer>();
        for(int i=2*n-1;i>=0;i--){
            int idx = i % n;
            while(!st.isEmpty() && st.peek() <= nums[idx]){
                st.pop();
            }
            if(i < n){
                nge[i] = st.isEmpty()?-1:st.peek();
            }

            st.push(nums[idx]);
        }
        return nge;
    }
}
