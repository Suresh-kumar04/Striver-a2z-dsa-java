package QuickSelect.KthLargestElement;

import java.util.Random;

public class Optimal {
     public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums , nums.length -k);
    }
      public int quickSelect(int[] nums , int k){
        Random r = new Random();
        int low = 0 ,  high = nums.length-1;
        while (low < high) {
            int pivot = nums[low + r.nextInt(high - low +1)];
            int s = low , e = high;
            while (s <= e) {
                while (nums[s] < pivot) {
                    s++;
                }
                while (nums[e] > pivot) {
                    e--;
                }
                if(s <=e ){
                    int t = nums[s];
                    nums[s] = nums[e];
                    nums[e] =t;
                    s++;
                    e--;
                }
            }
            if(k <= e) high = e;//shrink window to left
            else if(k >= s) low = s;//shirnk window to right
            else return nums[k];
            
        } 
        return  nums[k];
    }
}
