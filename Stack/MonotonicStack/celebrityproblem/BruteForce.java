package Stack.MonotonicStack.celebrityproblem;

public class BruteForce {
    public int celebrity(int[][] M) {
      int n= M.length;
      int[] knowMe = new int[n];
      int[]  ikonw = new int[n];
    
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i != j && M[i][j] == 1){
                    ikonw[i] ++;
                    knowMe[j]++;
                }
            }
        }

        for(int i=0;i<n;i++){
            if(ikonw[i] == 0 && knowMe[i] == n-1) return i; 
        }
        return -1;

    }
}
