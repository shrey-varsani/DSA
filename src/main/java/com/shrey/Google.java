package com.shrey;

public class Google {
    public static int maxSquare(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxArea = 0;

        // iterating over matrix
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(matrix[i][j] == 1) {
                    // go to max possible range for expansion
                    int rowsExp = rows - i;
                    int colsExp = cols - j;

                    // since using square, avoid rectangle
                    // take min of both expansions
                    int possExp = Math.min(rowsExp, colsExp);

                    // exp now in square form
                    for(int size = 1; size<=possExp; size++) {
                        // check for valid square
                        if(isValidSquare(matrix, i, j, size)) {
                            maxArea = Math.max(maxArea, size * size);
                        }
                    }
                }
            }
        }

        return maxArea;
    }

    public static boolean isValidSquare(int[][] mat, int r, int c, int size) {
        for(int i=r; i<r + size; i++) {
            for(int j=c; j<c+size; j++) {
                if(mat[i][j] == 0) return false;
            }
        }

        return true;
    }

    static int max = 0;
    public static int maxSquareRecur(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                helper(matrix, i, j);
            }
        }

        return max * max;
    }

    public static int helper(int[][] matrix, int r, int c) {

        if(r >= matrix.length || c >= matrix[0].length) return 0;
        int right = helper(matrix, r, c + 1);
        int down = helper(matrix, r + 1, c);
        int diagonal = helper(matrix, r + 1, c + 1);

        if(matrix[r][c] == 1) {
            int oneSize = Math.min(down, diagonal);
            int size = 1 + Math.min(right, oneSize);
            max = Math.max(max, size);
            return size;        // size won't use just return purpose
        } else return 0;        // break => go to another cell
    }

    public static int maxSquareDP(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        
        int[][] dp = new int[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(matrix[i][j] == 1) {
                    if(i == 0 || j == 0) dp[i][j] = 1;
                    else {
                        // count until now 
                        dp[i][j] = 1 + Math.min(
                            dp[i-1][j],
                            Math.min(dp[i][j-1], dp[i-1][j-1])
                        );
                    }

                    max = Math.max(max, dp[i][j]);
                }
            }
        }

        return max * max;
    }
}
