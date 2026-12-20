package dynamicprogramming.oneDdp.frogjump;

import java.util.Arrays;

public class Memoization {
    public int frogJump(int[] height){
        int n = height.length;
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        return solve(height,0,memo);
    }
    protected int solve(int[] height , int i , int[] memo){
        if(i == height.length-1) return 0;
        if(memo[i] != -1){
            return memo[i];
        }
        int one = Math.abs(height[i] - height[i+1]) + solve(height, i+1, memo);
        int two = Integer.MAX_VALUE;
        if (i+2 < height.length) {
            two = Math.abs(height[i] - height[i+2]) + solve(height, i+2, memo);
        } 
        return memo[i] = Math.min(one,two);
    }
}
