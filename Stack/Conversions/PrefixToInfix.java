package Stack.Conversions;

import Stack.Implementation.Stack;
//same as postfix to infix , here just start from back
public class PrefixToInfix {
    // +A*BC → (A+(B*C))
    private record Node(Node left, char val, Node right) {
    }

    public String convert(String prefix) {
        Stack<Node> stack = new Stack<>();
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char ch = prefix.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                stack.push(new Node(null, ch, null));
            } else {
                if (stack.size() < 2)
                    throw new IllegalArgumentException("Invalid prefix!!");

                Node left = stack.pop();
                Node right = stack.pop();
                stack.push(new Node(left, ch, right));
            }
        }
        if (stack.size() != 1)
            throw new IllegalArgumentException("Invalid prefix!!");
        StringBuilder sb = new StringBuilder();
        build(stack.pop(), sb);
        return sb.toString();
    }

    private void build(Node n, StringBuilder sb) {
        if (n.left == null || n.right == null) {
            sb.append(n.val);
            return;
        }
        sb.append('(');
        build(n.left, sb);
        sb.append(n.val);
        build(n.right, sb);
        sb.append(')');
    }
}