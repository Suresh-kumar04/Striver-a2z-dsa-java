package Stack.MonotonicStack.NGE;

import java.util.Arrays;

public class Brute {
    //O(n^2) TLE
     public int[] nextLargerElement(int[] arr) {
        int[] res = new int[arr.length];
        Arrays.fill(res , -1);
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] > arr[i]){
                res[i] = arr[j];
                break;
                }
            }
        }
        return res;
    }
}
