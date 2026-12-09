package Stack.MonotonicStack.SlidingWindowMaximum;


import Queue.CircularQueue;

public class Optimal {
     public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int j = 0;
        CircularQueue<Integer> dq = new CircularQueue<>();
        int[] res = new int[n-k+1];
        for(int i=0;i<n;i++){
            if(!dq.isEmpty() && dq.peek() <= i-k){
                dq.poll();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]){
                dq.removeLast();
            }
            dq.offer(i);
            if(i +1  >= k){
                res[j++] = nums[dq.peek()];
            }
        }
        return res;
    }
}
