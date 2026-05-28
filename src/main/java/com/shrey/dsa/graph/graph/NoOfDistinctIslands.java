package com.shrey.dsa.graph.graph;

import java.util.*;
public class NoOfDistinctIslands {
    // dfs
    public int noOfDistinctIslands(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] visited = new int[rows][cols];

        Set<List<String>> set = new HashSet<>();
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(visited[i][j] == 0 && grid[i][j] == 1) {
                    List<String> list = new ArrayList<>();   // to store indices
                    dfs(i, j, visited, grid, list, i , j);
                    
                    // after all neighbours are visited
                    // store them in set
                    set.add(list);
                }
            }
        }
       
        return set.size();
    }

    public void dfs(int row, int col, int[][] visited, int[][] grid, List<String> list, int row0, int col0) {
        visited[row][col] = 1;

        // for neighbours 
        // 4 directions

        int rows = grid.length;
        int cols = grid[0].length;

        list.add(toString(row - row0, col - col0));

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, -1, 0, 1};
        for(int i=0; i<4; i++) {
            int nRow = delRow[i] + row;
            int nCol = delCol[i] + col;

            if(nRow >= 0 && nRow < rows && nCol >= 0 && nCol < cols && 
                visited[nRow][nCol] == 0 && grid[nRow][nCol] == 1       // non-visited and 1
            ) {
                // go for dfs of neighbour
                dfs(nRow, nCol, visited, grid, list, row0, col0);
            }
        }

        // O(rows * cols * log(rows * cols) + (rows * cols * 4))
        // log(rows * cols) <= for set ( to store almost n * m in the worst case)
    }

    public String toString(int r, int c) {
        return Integer.toString(r) + " " + Integer.toString(c);
    }
}
