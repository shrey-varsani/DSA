package com.shrey.dsa.graph.graph;

public class ReplaceOWithX {
    public char[][] replaceOWithX(char[][] matrix) {
        // replace O if and only if it is surrounded by X
        // so O's at the border => their neighbours(in four directions) will not able to be changed to 'X'
        // O should be surrounded by 'X'

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] visited = new int[rows][cols];

        // check for the bourdries
        
        // rows(first and the last)

        // first and last row => Iterating over columns
        for(int j=0; j<cols; j++) { 
            // first row
            if(visited[0][j] == 0 && matrix[0][j] == 'O') {
                // mark their neighbours as visited => will not able to be changed to 'X'
                dfs(matrix, visited, 0, j);
            }

            // last row
            if(visited[rows - 1][j] == 0 && matrix[rows - 1][j] == 'O') {
                // mark their neighbours as visited => will not able to be changed to 'X'
                dfs(matrix, visited, rows - 1, j);
            }
        }

        // cols(first and the last)

        // first and last cols => Iterating over rows
        for(int i=0; i<rows; i++) { 
            // first row
            if(visited[i][0] == 0 && matrix[i][0] == 'O') {
                // mark their neighbours as visited => will not able to be changed to 'X'
                dfs(matrix, visited, i, 0);
            }

            // last row
            if(visited[i][cols - 1] == 0 && matrix[i][cols - 1] == 'O') {
                // mark their neighbours as visited => will not able to be changed to 'X'
                dfs(matrix, visited, i, cols - 1);
            }
        }

        //  in remaining part of matrix
        /*
        No need to check in the remaining part of the matrix
        all non changable O's will be marked as 1 already
        
        all O's those are still non visited will be changed in X
         */
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(visited[i][j] == 0 && matrix[i][j] == 'O') {
                    matrix[i][j] = 'X';
                }
            }
        }

        return matrix;
    }

    public void dfs(char[][] matrix, int[][] visited, int currRow, int currCol) {
        // do dfs
        visited[currRow][currCol] = 1;
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, -1, 0, 1};

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0; i<4; i++) {
            int nRow = currRow + delRow[i];
            int nCol = currCol + delCol[i];

            if(nRow >= 0 && nCol >= 0 && nRow < rows && nCol < cols
                && visited[nRow][nCol] == 0 && matrix[nRow][nCol] == 'O'        // iterating over O's not X's
            ) { 
                // marks neighbours as visited
                // call dfs
                dfs(matrix, visited, nRow, nCol);
            }
        }
    }

    public static void main(String[] args) {
        char[][] matrix = {
                            {'X','X','X','X'},
                            {'X','O','O','X'},
                            {'X','X','O','X'},
                            {'X','O','X','X'}
                        };

        ReplaceOWithX obj = new ReplaceOWithX();
        char[][] res = obj.replaceOWithX(matrix);
        for(char[] rows: res) {
            for(char i: rows) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
