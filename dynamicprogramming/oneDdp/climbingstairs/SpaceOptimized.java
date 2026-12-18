package dynamicprogramming.oneDdp.climbingstairs;

public class SpaceOptimized {
    public int climbStairs(int n){
        if(n <=1 ) return 1;
        int prev= 1 , curr =1;
        for (int i = n-2; i >=0; i--) {
            int next = prev + curr;
            prev = curr;
            curr=next;
        }
        return curr;
    }
}
