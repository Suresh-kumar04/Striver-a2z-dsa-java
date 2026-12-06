package PriorityQueue.KthLargestElement;

import java.util.Arrays;

public class Brute {
    // Given an integer array nums and an integer k, return the kth largest element in the array.

    // Note that it is the kth largest element in the sorted order, not the kth distinct element.

     public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length -k];
    }
}
