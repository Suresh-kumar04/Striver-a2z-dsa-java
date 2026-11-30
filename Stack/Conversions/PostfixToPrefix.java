package Stack.Conversions;

import Stack.Implementation.Stack;

public class PostfixToPrefix {
    //ABC*+ → +A*BC
    private final record Node(Node left , char val) {}

    public String convert(String postfix){
        Stack<Node> st = new Stack<>();
        for(char ch : postfix.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                st.push(new Node(null, ch));
            }else{
                Node left = st.pop();
                st.push(new Node(left,ch));
            }
        }
        StringBuilder sb = new StringBuilder();
        build(st.pop(), sb);
        return sb.toString();

    }
    private void build(Node n , StringBuilder sb){
        if(n.left == null){
            sb.append(n.val);
            return ;
        }
        build(n.left, sb);
    }
}
