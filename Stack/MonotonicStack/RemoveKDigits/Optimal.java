package Stack.MonotonicStack.RemoveKDigits;

import Stack.Implementation.Stack;

public class Optimal {
    //Given string num representing a non-negative integer num, and an integer k, return the smallest possible integer after removing k digits from num.
     public String removeKdigits(String nums, int k) {
       Stack<Character> st = new Stack<>();
       int n = nums.length();
       StringBuilder sb = new StringBuilder();
       for(int i=0;i<n;i++){
            char ch = nums.charAt(i);
            while(!st.isEmpty() && k>0 && st.peek()-'0' > ch-'0'){
                st.pop();
                k--;
            }
            st.push(ch);
       }
        while (k >0){//edge case 3
            st.pop();
            k--;
        }
        if(st.isEmpty()) return "0";//edge case 1
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        int i = sb.length()-1;
        while(i> 0&& sb.charAt(i) == '0'){
            sb.deleteCharAt(i--);//edge case 2
        }
        return sb.reverse().toString();
    }
}
