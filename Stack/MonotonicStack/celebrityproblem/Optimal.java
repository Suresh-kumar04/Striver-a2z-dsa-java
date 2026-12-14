package Stack.MonotonicStack.celebrityproblem;


public class Optimal {
       public int celebrity(int[][] M) {
            int top = 0 ,down = M.length;
            while (top < down) {
                if(M[top][down]  == 1){
                    top++;
                }else if(M[down][top] == 1){
                    down--;
                }else{
                    top++;
                    down--;
                }
            }
            if(top > down) return -1;
            for (int i = 0; i < M.length; i++) {
                if (i == top) {
                    continue;
                }
                if(M[i][top] == 0 || M[top][i] == 1) return -1;
            }
            return top;
       } 
   
}
