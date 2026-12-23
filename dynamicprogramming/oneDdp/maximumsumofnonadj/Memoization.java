package dynamicprogramming.oneDdp.maximumsumofnonadj;

import java.util.Arrays;

public class Memoization {
    class Solution {
    public int nonAdjacent(int[] nums) {
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);

        return solve(nums, 0, memo);
    }

    int solve(int[] nums, int i, int[] memo) {

        if (i >= nums.length) {
            return 0;
        }

        if (memo[i] != -1) {
            return memo[i];
        }

        // Take current element
        int take = nums[i] + solve(nums, i + 2, memo);

        // Don't take current element
        int notTake = solve(nums, i + 1, memo);

        return memo[i] = Math.max(take, notTake);
    }
}
}
