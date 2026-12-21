package dynamicprogramming.oneDdp.frogjumpwithKsteps;

public class CircularArray {
    public int frogJump(int[] height, int k) {
        //O(k) space
    int n = height.length;
    int size = Math.min(k, n - 1) + 1;
    int[] dp = new int[size];   // circular array

    for (int i = n - 2; i >= 0; i--) {
        int min = Integer.MAX_VALUE;
        int last = i + Math.min(k, n - 1 - i);

        for (int j = i + 1; j <= last; j++) {
            int cost = Math.abs(height[i] - height[j]) + dp[j % size];
            min = Math.min(min, cost);
        }
        dp[i % size] = min;
    }
    return dp[0];
}
}
