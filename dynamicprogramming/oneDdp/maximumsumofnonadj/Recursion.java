package dynamicprogramming.oneDdp.maximumsumofnonadj;

public class Recursion {
      public int nonAdjacent(int[] nums) {
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);
        return solve(nums, 0);
    }

    int solve(int[] nums, int i) {
        if (i >= nums.length) {
            return 0;
        }

        int max = 0;

        for (int j = i; j < nums.length; j++) {
            int take = nums[j] + solve(nums, j + 2);
            max = Math.max(max, take);
        }

        return max;
    }
}
