package Stack.MonotonicStack.SumOfSubarrayRanges;

public class Brute {
    // You are given an integer array nums. The range of a subarray of nums is the difference between the largest and smallest element in the subarray.

// Return the sum of all subarray ranges of nums.
      public long subArrayRanges(int[] nums) {
        int min = (int)1e9;
        int max = (int)-1e9;
        long sum =0;
        for(int i=0;i<nums.length;i++){
            min = nums[i];max = nums[i];
            for(int j = i+1 ; j < nums.length;j++){
                min = Math.min(min , nums[j]);
                max = Math.max(max , nums[j]);
            sum += max - min;
            }
        }        
        return sum;
    }
}
