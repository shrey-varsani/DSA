package com.shrey.dsa.recursion;
import java.util.*;

public class NQueens {

    static void nQueens(char[][] board, int row, int n, List<List<String>> result) {
            // base case
            /*
            if we reach the index next to no of rows => All rows completed
            // all queens filled add the answer
            */

            if(row == n) {      // all rows completed
                // new list of answers
                List<String> ans = new ArrayList<>();
                for(char[] currRow: board) {
                    ans.add(new String(currRow));
                }
                result.add(ans);
                return;
            }
        
        for(int col=0; col<n; col++) {
            // move in all columns
            if(isSafe(board, row, col, n)) {    // row => current row
                board[row][col] = 'Q';
                nQueens(board, row + 1, n, result);
                board[row][col] = '.';
            }
        }
    }

    static boolean isSafe(char[][] board, int currRow, int col, int n) {

        // check horizontally
        for(int i=0; i<col; i++) {
            // row check currRow constant, move i pointer 
            if(board[currRow][i] == 'Q') return false;
        }

        // check vertically
        for(int j=0; j<currRow; j++) {        // fix n queens means n cols
            // row check currRow constant, move i pointer 
            if(board[j][col] == 'Q') return false;
        }

        // check diagonally

        // left diagonal
        // check for prev as queen won't be placed in the next row at this point
        for(int i=currRow-1, j=col-1; i>=0 && j >= 0; i--,j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        // right diagonal
        for(int i=currRow-1, j=col + 1; i>=0 && j < n; i--,j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    static List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];

        // initialize with some character
        for(char[] row: board) {
            Arrays.fill(row, '.');
        }
        nQueens(board, 0, n, res);      // update the result
        return res;
    }

    public static void main(String[] args) {
        int n = 4;
        for(List<String> row: solveNQueens(n)) {
            System.out.print(row + " ");
        }
    }
}
