package Stack.MonotonicStack.LargestRectangleInHistogram.MaximalRectangle;

import Stack.MonotonicStack.LargestRectangleInHistogram.Optimal;

public class MaximalRectangle extends Optimal {
     public int maximalRectangle(char[][] matrix) {
         int m = matrix.length;
        int n = matrix[0].length;
        int max =0;

        int[][] preSum = new int[m][n];
        for(int col = 0 ; col < n ;col++){
            int sum =0;
            for (int row = 0; row < m; row++) {
                sum += matrix[row][col] - '0';
                if(matrix[row][col] == '0') sum =0;
                preSum[row][col] = sum;
            }
        }
        for (int i = 0; i < m; i++) {
            max = Math.max(max ,largestRectangleArea(preSum[i]));
        }
        return max;
        
    }
}
