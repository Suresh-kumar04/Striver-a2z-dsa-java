package Stack.MonotonicStack.OnlineStockSpan;

import java.util.*;

public class StockSpanner {
    //O(n^2) Tle
    Stack<Integer> st = new Stack<>();
    public StockSpanner() {
        this.st = new Stack<>();
    }
    
    public int next(int price) {
        int max =1;
        for(int i =st.size()-1;i>=0 && st.get(i) <= price;i--){
            max++;
        }
        st.push(price);
        return max;
    }
}
