package dynamicprogramming.oneDdp.maximumsumofnonadj;

public class Tabulation {
    public int nonAdjacent(int[] nums) {
        int[] dp = new int[nums.length+2];
        for (int i = nums.length-1; i >=0; i--) {
            int take = nums[i] + dp[i+2];
            int notTake = dp[i+1];
            dp[i] = Math.max(take, notTake);
        }
        return dp[0];
    }
}
