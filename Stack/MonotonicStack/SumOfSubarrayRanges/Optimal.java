package Stack.MonotonicStack.SumOfSubarrayRanges;
import Stack.Implementation.Stack;
public class Optimal {
     Stack<Integer> st = new Stack<>();
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }
    int[] nse(int[] nums){
        int n = nums.length;
        int res[] = new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]){
                st.pop();
            }
            if(st.isEmpty()) res[i] = n;
            else res[i] = st.peek();
            st.push(i);
        }
        st.clear();
        return res;
    }
    int[] psee(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){       //take <=
            while(!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();
            res[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();
        return res;
    }
    long sumMin(int[] nums){
        int[] nse = nse(nums);
        int[] psee = psee(nums);
        long minSum = 0;
        for(int i=0;i<nums.length;i++){
            minSum = minSum + (long)nums[i] * (nse[i]-i)* (i-psee[i]);
        }
        return minSum;
    }

    long sumMax(int[] nums){
        int[] nge = nge(nums);
        int[] pgee = pgee(nums);
        long maxSum =0;
        for(int i=0;i<nums.length;i++){
            maxSum = maxSum + (long)nums[i] * (nge[i]-i) * (i-pgee[i]);
        } 
        return maxSum;
    }

    int[] nge(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        for(int i= n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();
            res[i] = st.isEmpty()?n:st.peek();
            st.push(i);
        }
        st.clear();
        return res;
    }
    int[] pgee (int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]) st.pop();
            res[i] = st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();
        return res;
    }

}
