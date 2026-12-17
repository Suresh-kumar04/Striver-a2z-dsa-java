package dynamicprogramming.fibonacci;

public class OptimalFib {
    public int fib(int n){
        if(n <= 1) return n;
        int num1=0;
        int num2 =1;
        for (int i = 2; i < n; i++) {
            int sum = num1 + num2;
            num1 = num2;
            num2 = sum;
        }
        return  num2;
    }
}
