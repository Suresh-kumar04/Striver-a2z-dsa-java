package Stack.MonotonicStack.LargestRectangleInHistogram;

import Stack.Implementation.Stack;

public class BruteForce {
    Stack<Integer> st ;
    int n =0;
    public int largestRectangleArea(int[] heights) {
        n = heights.length;
        int[] nse = nse(heights);
        int[] pse = pse(heights);
        int max = 0;
        for(int i=0;i<n;i++){
            max = Math.max(max ,(nse[i] - pse[i] - 1) * heights[i]);
        }
        return max;
    }
    public int[] nse(int[] heights){
        st = new Stack<>();
        int[] res = new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && heights[st.peek()] >=heights[i] ) st.pop();

            res[i] = st.isEmpty()?n:st.peek();
            st.push(i);
        }
        return res;
    }
    public int[] pse(int[] heights){
    st = new Stack<>();
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>= heights[i]) st.pop();

            res[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return res;
    }
}
