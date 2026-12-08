package QuickSelect;

import java.util.Random;

public class QuickSelect {
    // Hoare style quickselect
    public int quickSelect(int[] nums , int k){
        int low =0 ,high =  nums.length-1;
        while (low < high) {
            int p = partition(nums, low, high);
             if (p <=k) low = p;
            else high = p-1;
        }
        return nums[low];
    }
    static int partition(int[] nums,int low , int high){
        Random r = new Random();
        int pivot = nums[r.nextInt(high - low +1) + low];
        int s = low , e = high;
        while (s <= e) {
            while (s <= high && nums[s] <pivot) {
                s++;
            }
            while (e >= low && nums[e] > pivot) {
                e--;
            }
            if(s <= e){
                int t = nums[e];
                nums[e] = nums[s];
                nums[s] = t;
                e--;
                s++;
            }
        }
        return s;
    }
}
