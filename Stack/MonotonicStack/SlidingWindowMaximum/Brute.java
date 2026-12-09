package Stack.MonotonicStack.SlidingWindowMaximum;

public class Brute {
    //tle
       public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int max[] = new int[n-k+1];

        for(int i =0;i<n-k+1;i++){
            int maxi =-(int)1e9;
            for(int j=i ; j < i+k;j++){
                maxi = Math.max(nums[j] , maxi);
            }
             max[i] = maxi;
        }
    return max;

    }
}
