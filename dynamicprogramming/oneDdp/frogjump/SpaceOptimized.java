package dynamicprogramming.oneDdp.frogjump;

public class SpaceOptimized {
    public int frogJump(int[] height){
        int prev =0, curr =0,min = Integer.MAX_VALUE;
        for (int i = height.length-2;i>=0;i--) {
            int one = Math.abs(height[i] - height[i+1]) + curr;
            int two = Integer.MAX_VALUE;
            if(i + 2 < height.length){
                two = Math.abs(height[i] - height[i+2]) + prev;
            } 
            min = Math.min(one, two);
            prev = curr;
            curr = min;
        }
        return curr;
        
    }
}
