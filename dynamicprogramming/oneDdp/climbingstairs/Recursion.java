package dynamicprogramming.oneDdp.climbingstairs;

public class Recursion {
     public int climbStairs(int n) {
        if(n <= 1)  return 1;
        return climbStairs(n-1) + climbStairs(n-2);
     }
}
