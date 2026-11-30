package Stack.Conversions;

import Stack.Implementation.Stack;

public class InfixToPrefix {
    // Reverse infix, convert to postfix with reversed associativity handling, then reverse the result to get prefix.
    public String convert(String infix){
//         Infix:  a^b^c
//         Prefix: ^a^bc

        StringBuilder inp = new StringBuilder(infix);
        inp.reverse();

        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<Character>();

        for(char ch : inp.toString().toCharArray()){
            if(ch == ')'){
                st.push(ch);
            }else if(Character.isAlphabetic(ch) || Character.isDigit(ch)){
                sb.append(ch);
            }else if(ch == '('){
                while (!st.isEmpty() && st.peek() != ')') {
                    sb.append(st.pop());
                }
                st.pop();
            }else{
                while (!st.isEmpty()
                 // Same as infix to postfix, but when precedence is equal, push to stack
                // except when both operators are ^.
                    && (Precedence.prec(ch) < Precedence.prec(st.peek())
                    //there u didnt pop when both ^ but here u pop
                    || ch=='^' && st.peek() =='^' )) {
                    sb.append(st.pop());
                }
                st.push(ch);
            }
        }
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
