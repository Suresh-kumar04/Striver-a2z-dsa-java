package dynamicprogramming.oneDdp.frogjumpwithKsteps;

public class Recursion {
     public int frogJump(int[] heights, int k) {
        return solve(heights,k,0);
    }
    public int solve(int[] heights , int k , int i){
        if(i == heights.length-1)return 0;
        int min = Integer.MAX_VALUE;
        for(int j =i+1;j<=Math.min(i+k , heights.length-1);j++){
            int sum = Math.abs(heights[i] - heights[j]) + solve(heights,k,j);
            min = Math.min(min , sum);
        }
        return min;
    }
}
