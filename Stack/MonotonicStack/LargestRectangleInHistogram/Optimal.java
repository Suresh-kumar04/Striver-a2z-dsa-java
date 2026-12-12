package Stack.MonotonicStack.LargestRectangleInHistogram;

import Stack.Implementation.Stack;

public class Optimal {
    public static int  largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int max =0;
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                //stack initailly stores pse , so when we encounter a  smaller element , its NSE . this is when we calucate the area . we find nse and pse on the fly


                int element = heights[st.pop()];
                int nse = i;
                int pse = st.isEmpty()?-1:st.peek();

                max = Math.max(max , element * (nse - pse -1));
            }
            st.push(i);
        }
        //add remaining
        //*
        // bars left on the stack means they have no smaller bar to their right, so nse = n  
        //since they can cover the entire width from their pse to the end of the histogram
        while(!st.isEmpty()){
            int element = heights[st.pop()];
            //for last element , nse will be at index n
            int nse = n;
            //likewise for pse , if stack is empty then pse will be -1 else it will be the top of stack

            // since we only look after nse and before pse , we can use n and -1 as the default values for nse and pse respectively
            int pse = st.isEmpty() ?-1:st.peek();
            max = Math.max(max , element * (nse - pse - 1));
        }
        return max;
    }
}
