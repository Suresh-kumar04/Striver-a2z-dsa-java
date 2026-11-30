package Stack.Conversions;

import Stack.Implementation.Stack;

public class PostfixToPrefix {
    private record Node(Node left, char val, Node right) {
    }

    public String convert(String postfix) {
        Stack<Node> st = new Stack<>();
        for (char ch : postfix.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                st.push(new Node(null, ch, null));
                
            } else {
                if (st.size() < 2)
                    throw new IllegalArgumentException("Invalid postfix!!");
                Node right = st.pop();
                Node left = st.pop();
                st.push(new Node(left, ch, right));
            }
        }
        if (st.size() != 1)
            throw new IllegalArgumentException("Invalid postfix!!");

        StringBuilder sb = new StringBuilder();
        build(st.pop(), sb);
        return sb.toString();
    }

    private void build(Node n, StringBuilder sb) {
        sb.append(n.val);
        if (n.left == null)
            return;
        build(n.left, sb);
        build(n.right, sb);
    }
}