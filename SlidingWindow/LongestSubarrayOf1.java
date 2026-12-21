package SlidingWindow;

public class LongestSubarrayOf1 {
    //ques :You are given a binary array nums, you should delete one element from it.

    // Return the size of the longest non-empty subarray containing only 1's in the resulting array. Return 0 if there is no such subarray.
     public int longestSubarray(int[] nums) {
        // remove 1 element(0)
        // soo keep track largest window with 1 and max of 1 zero
        // whhy 1 zero? remove it end and u have max window of 1's
        int left=0,zeros=0,res=0;
        for(int right =0;right<nums.length;right++){
            if(nums[right] == 0) zeros++;
            while(zeros >1){
                if(nums[left] ==0) zeros--;
                left++;
            }
            res = Math.max(res , right-left); //no -1 to exclude that one 0
        }
        return res;
    }
}
