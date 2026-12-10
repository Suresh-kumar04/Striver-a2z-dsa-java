package Stack.MonotonicStack.TrappingRainWater;

public class Bruteforce {
     public int trap(int[] nums) {
        int n = nums.length;
        int total=0;
        int[] prefixMax = new int[n] , suffixMax = new int[n];
        prefixMax[0] = nums[0];
        for(int i=1;i<n;i++){
            prefixMax[i] = Math.max(prefixMax[i-1] , nums[i]);
        }
        suffixMax[n-1] = nums[n-1];
        for(int i= n-2 ; i>=0;i--){
            suffixMax[i] = Math.max(nums[i] , suffixMax[i+1]);
        }

        for(int i=0;i<n;i++){
            total+= Math.min(prefixMax[i] , suffixMax[i]) - nums[i];
        }

        return total;
    }
}
