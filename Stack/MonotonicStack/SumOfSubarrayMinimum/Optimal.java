package Stack.MonotonicStack.SumOfSubarrayMinimum;

import Stack.Implementation.Stack;

public class Optimal {
    public int sumSubarrayMins(int[] arr) {
        final int MOD = 1_000_000_007;
        int n = arr.length;
        int[] nse = nse(arr);
        //previous smaller or equal
        //Because of duplicates. Without a tie-break, a subarray that contains two equal minimums gets counted twice, once for each of them.
        // The rule is that every subarray must be owned by exactly one element. So one side stops at equal values and the other side doesn't:

        // psee stops at a previous element that is smaller or equal.
        // nse stops only at a next element that is strictly smaller.

        // That makes each subarray belong to its leftmost minimum.
        int[] psee = psee(arr);
        long totalSubArr = 0;
        for (int i = 0; i < n; i++) {
            int left = i - psee[i];
            int right = nse[i] - i;
                                        //arr[i] is mininmum for left and right subarray
                                        //could overflow
            totalSubArr = (totalSubArr + (long)arr[i] * left * right) % MOD;
        }
        return (int) totalSubArr;
    }

    int[] nse(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            res[i] = st.isEmpty() ? n : st.peek();
            //store index
            st.push(i);
        }
        return res;
    }

    int[] psee(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
                                            //to avoid tie break , take <= also
            while (!st.isEmpty() && arr[st.peek()] > arr[i])
                st.pop();
            if (st.isEmpty())
                res[i] = -1;
            else
                res[i] = st.peek();
            st.push(i);
        }
        return res;
    }
}
