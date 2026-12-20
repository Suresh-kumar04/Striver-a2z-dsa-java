package dynamicprogramming.oneDdp.frogjump;

public class Recursion {
   public int frogJump(int[] height) {
        return solve(0, height);
    }
    
    private int solve(int i, int[] height) {
        if (i == height.length - 1) return 0;

        int one = Math.abs(height[i] - height[i + 1])
                  + solve(i + 1, height);
        int two = Integer.MAX_VALUE;

        if (i + 2 < height.length) {
            two = Math.abs(height[i] - height[i + 2])
                  + solve(i + 2, height);
        }

        return Math.min(one, two);
    }
}
