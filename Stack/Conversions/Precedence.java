package Stack.Conversions;


public class Precedence {
   static int prec(char c) {
    if (c == '^') return 3;
    if (c == '*' || c == '/') return 2;
    if (c == '+' || c == '-') return 1;
    return -1;   // '(' and anything else
}
}
