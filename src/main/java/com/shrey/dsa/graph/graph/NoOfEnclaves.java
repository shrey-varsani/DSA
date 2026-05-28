package com.shrey.dsa.graph.graph;

import java.util.*;

class EnclavePair {
    int row, col;
    public EnclavePair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
public class NoOfEnclaves {

    public int numberOfEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] visited = new int[rows][cols];

        // bfs => add in queue
        Queue<EnclavePair> que = new LinkedList<>();
        // check for entire grid
        // for(int i=0; i<rows; i++) {      O(n * m)
        //     for(int j=0; j<cols; j++) {
        //         if(visited[i][j] == 0 && grid[i][j] == 1) {
        //             visited[i][j] = 1;
        //             que.offer(new Pair(i, j)); 
        //         }
        //     }
        // }

        // or check for the bourdries 
        // first and last row => Iterating over cols

        for(int j=0; j<cols; j++) {
            // first row
            if(visited[0][j] == 0 && grid[0][j] == 1) {
                que.offer(new EnclavePair(0, j));
                visited[0][j] = 1;
            }

            // last row
            if(visited[rows - 1][j] == 0 && grid[rows - 1][j] == 1) {
                que.offer(new EnclavePair(rows - 1, j));
                visited[rows - 1][j] = 1;
            }
        }

        // first and last col => Iterating over rows
        for(int i=0; i<rows; i++) {
            // first col
            if(visited[i][0] == 0 && grid[i][0] == 1) {
                que.offer(new EnclavePair(i, 0));
                visited[i][0] = 1;
            }

            // last col
            if(visited[i][cols - 1] == 0 && grid[i][cols - 1] == 1) {
                que.offer(new EnclavePair(i, cols - 1));
                visited[i][cols - 1] = 1;
            }
        }

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};

        while(!que.isEmpty()) {
            EnclavePair pair = que.poll();
            int currRow = pair.row;
            int currCol = pair.col;

            for(int i=0; i<4; i++) {
                int nRow = currRow + dRow[i];
                int nCol = currCol + dCol[i];

                if(nRow >= 0 && nCol >= 0 && nRow < rows && nCol <cols
                    && visited[nRow][nCol] == 0 && grid[nRow][nCol] == 1
                ) {
                    visited[nRow][nCol] = 1;
                    que.offer(new EnclavePair(nRow, nCol));
                }
            }
        }

        int count = 0;
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(visited[i][j] == 0 && grid[i][j] == 1) {
                    count++;
                }
            }
        }
        
        return count;
    }   
}
