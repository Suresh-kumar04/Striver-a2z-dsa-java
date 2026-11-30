package Stack.Conversions;
import Stack.Implementation.Stack;

public class InfixTOPostfix {
    //a+b * (c^d-e)
    public String convert(String infix){
       
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<Character>();
        for(char ch : infix.toCharArray()){
            if(ch==' ') continue;
            if(Character.isAlphabetic(ch) || Character.isDigit(ch)){
                sb.append(ch);
            }
            else if(ch == '('){
                st.push(ch);
            }else if(ch == ')'){
                while (!st.isEmpty() && st.peek()!='(') {
                    sb.append(st.pop());
                }
                st.pop();
            }else{
                while (!st.isEmpty() && Precedence.prec(ch) <= Precedence.prec(st.peek())) {
                    //^ is right associative, so when the incoming ^ meets a ^ on top of the stack, the old one must wait. You don't pop it                
                    if(ch=='^' && st.peek() == '^') break;
                    sb.append(st.pop());
                }
                st.push(ch);
            }
        }
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.toString();
    } 
}
