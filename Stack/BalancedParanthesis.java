package Stack;

import Stack.Implementation.Stack;

public class BalancedParanthesis {
    public boolean isValid(String s) {
        // Given string str containing just the characters '(', ')', '{', '}', '[' and ']', check if the input string is valid and return true if the string is balanced otherwise return false.
         Stack<Character> st = new Stack<>();
        if((s.length() & 1 ) == 1) return false;
        for(char ch : s.toCharArray()){
            if(ch=='[' || ch =='{' || ch == '('){
                st.push(ch);
            }else{
                if(st.isEmpty()) return false;
                if(st.peek() == '[' && ch != ']')return false;
                else if(st.peek() =='{' && ch != '}') return false;
                else if(  st.peek() == '(' && ch != ')' ) return false; 
                st.pop();
            }
        }
        return st.isEmpty();
    }
}
