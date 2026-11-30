package Stack.Conversions.PostfixToInfix;

import Stack.Implementation.Stack;

public class PostfixToInfix {
    //O(n^2)
    public String convert(String postfix){
        Stack<String> st = new Stack<>();

        for(char ch : postfix.toCharArray()){
            if(Character.isAlphabetic(ch) || Character.isDigit(ch)){
                st.push(String.valueOf(ch));
            }else{
                String right = st.pop();
                String left = st.pop();
                st.push("("+left + ch + right + ")" );
            }
        }
        return st.pop();
    }
}
