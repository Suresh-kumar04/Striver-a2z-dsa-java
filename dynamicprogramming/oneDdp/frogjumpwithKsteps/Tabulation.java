package dynamicprogramming.oneDdp.frogjumpwithKsteps;

public class Tabulation {
   public int frogJump(int[] height, int k) {
        int[] dp = new int[height.length];

        dp[height.length-1] = 0;//base case

        for(int i = height.length-2; i >= 0; i--) {
            dp[i] = Integer.MAX_VALUE; // no jump tried yet

            for(int j = i+1; j <= Math.min(i+k, height.length-1); j++) {
                int cost = Math.abs(height[i] - height[j]) + dp[j];
                dp[i] = Math.min(dp[i], cost);
            }
        }

        return dp[0];
    }
}
