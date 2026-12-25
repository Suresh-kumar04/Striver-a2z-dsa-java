package dynamicprogramming.oneDdp.maximumsumofnonadj;

public class SpaceOtimized {
     public int nonAdjacent(int[] nums) {
        int next1 = 0; // dp[i + 1]
        int next2 = 0; // dp[i + 2]

        for (int i = nums.length - 1; i >= 0; i--) {
            int take = nums[i] + next2;
            int notTake = next1;

            int curr = Math.max(take, notTake);

            next2 = next1;
            next1 = curr;
        }
        return next1;
    }
}
