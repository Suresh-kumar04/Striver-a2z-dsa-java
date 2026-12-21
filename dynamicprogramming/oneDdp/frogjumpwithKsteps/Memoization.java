package dynamicprogramming.oneDdp.frogjumpwithKsteps;

import java.util.Arrays;

public class Memoization {
  //O(n*k)
    public int frogJump(int[] heights, int k) {
        int[] memo = new int[heights.length];
        Arrays.fill(memo, -1);
        return solve(heights,k,0,memo);
    }
    public int solve(int[] heights , int k , int i,int[] memo){
        if(i == heights.length-1)return 0;
        if(memo[i] != -1) return memo[i];
        int min = Integer.MAX_VALUE;
        for(int j =i+1;j<=Math.min(i+k , heights.length-1);j++){
            int sum = Math.abs(heights[i] - heights[j]) + solve(heights,k,j,memo);
            min = Math.min(min , sum);
        }
        return memo[i] =min;
    }
}
