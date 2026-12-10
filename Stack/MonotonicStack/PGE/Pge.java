package Stack.MonotonicStack.PGE;

import Stack.Implementation.Stack;

public class Pge {
    public static int[] previousGreaterElement(int[] nums){
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int[] pge = new int[n];
        for (int i = 0; i < pge.length; i++) {
            while (!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
            }
            if(st.isEmpty()) pge[i] = -1;
            else pge[i] = st.peek();

            st.push(nums[i]);
        }
        return pge;
    }
}
