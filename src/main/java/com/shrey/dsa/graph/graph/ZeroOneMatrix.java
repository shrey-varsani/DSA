package com.shrey.dsa.graph.graph;

import java.util.LinkedList;
import java.util.Queue;

class MatrixCell {
    int row, col, time;
    public MatrixCell(int row, int col, int time) {
        this.row = row;
        this.col = col;
        this.time = time;
    }
}

public class ZeroOneMatrix {
    // or min distance from 1 to reach 0

    public int[][] nearest(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // do bfs 
        // digonal distance = change in row + change in column
        int[][] visited = new int[rows][cols];
        int[][] distance = new int[rows][cols];

        Queue<MatrixCell> que = new LinkedList<>();
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(grid[i][j] == 1) {
                    que.add(new MatrixCell(i, j, 0)); // initial time
                    visited[i][j] = 1;
                } else {
                    visited[i][j] = 0;
                }
            }
        }

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};

        while(!que.isEmpty()) {
            MatrixCell currPair = que.poll();
            int currRow = currPair.row;
            int currCol = currPair.col;
            int currTime = currPair.time;

            // put in distance matrix for currPair
            distance[currRow][currCol] = currTime;

            // four directions (valid directions check)
            for(int i=0; i<4; i++) {
                int nRow = currRow + dRow[i];
                int nCol = currCol + dCol[i];

                if(nRow >= 0 && nCol >= 0 && nRow < rows && nCol < cols
                    && visited[nRow][nCol] != 1
                ) {
                    // update the distance in distance[][]

                    visited[nRow][nCol] = 1;
                    que.add(new MatrixCell(nRow, nCol, currTime + 1));
                }
            }
        }

        return distance;
    }
}
