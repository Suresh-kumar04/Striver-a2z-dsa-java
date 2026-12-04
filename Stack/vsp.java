package Stack;

import Stack.Implementation.Stack;

public class vsp {
    public boolean isValid(String s) {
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
