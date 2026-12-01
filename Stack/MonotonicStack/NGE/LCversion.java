package Stack.MonotonicStack.NGE;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
/*
The next greater element of some element x in an array is the first greater element that is to the right of x in the same array.

You are given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.

For each 0 <= i < nums1.length, find the index j such that nums1[i] == nums2[j] and determine the next greater element of nums2[j] in nums2. If there is no next greater element, then the answer for this query is -1.

Return an array ans of length nums1.length such that ans[i] is the next greater element as described above.

*/
public class LCversion {
      public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] res = new int[nums1.length];
        Map<Integer, Integer> map = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();

        // find all NGE of nums2
        for(int j = nums2.length - 1; j >= 0; j--) {
            while(!st.isEmpty() && st.peek() <= nums2[j]) {
                st.pop();
            }

            map.put(nums2[j], st.isEmpty() ? -1 : st.peek());

            st.push(nums2[j]);
        }

        int i = 0;
        for(int num : nums1) {
            res[i++] = map.getOrDefault(num, -1);
        }

        return res;
    }
}
