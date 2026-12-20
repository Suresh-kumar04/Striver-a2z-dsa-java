package dynamicprogramming.oneDdp.frogjump;

public class Tabulation {
    public int frogJump(int[] height){
        int[] dp = new int[height.length];
        dp[dp.length-1] =0;//base case in memo solution
        for (int i = height.length-1; i>=0; i--) {   
            int one = Math.abs(height[i] - height[i+1]) + dp[i+1];
            int two = Integer.MAX_VALUE;
            if(i + 2 < height.length){
                two =Math.abs( height[i] -height[i+2]) + dp[i+2];
            }
            dp[i] = Math.min(one, two);
        }
        return dp[0];
    }
}
