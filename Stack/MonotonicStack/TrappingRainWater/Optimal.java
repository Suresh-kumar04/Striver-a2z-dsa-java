package Stack.MonotonicStack.TrappingRainWater;

public class Optimal {
     public int trap(int[] nums) {
        int n = nums.length;
        int total=0;
        int leftMax =0,rightMax =0,l=0,r=n-1;
        while(l < r){
            if(nums[l] <= nums[r]){
                if(leftMax > nums[l]){
                   total += leftMax - nums[l];
                }else{
                    leftMax = nums[l];
                }
                l++;
            }else{
                if(rightMax > nums[r] ){
                    total +=rightMax - nums[r] ;
                }else{
                    rightMax = nums[r];
                }
                r--;
            }
        }
        return total;
    }
}
