package com.shrey.dsa.graph.graph;

import java.util.*;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        // dfs

        int rows = grid.length;
        int cols = grid[0].length;

        int islands = 0;

        boolean[][] visited = new boolean[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(grid[i][j] == '1' && !visited[i][j]) {
                    islands++;
                    dfs(grid, i, j, visited);
                }
            }
        }

        return islands;
    }

    public void dfs(char[][] grid, int row, int col, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length;

        if(row < 0 || col < 0 || row > rows || col > cols) return;
        if(grid[row][col] == '0' || visited[row][col] == true) return;

        visited[row][col] = true;

        dfs(grid, row - 1, col, visited);
        dfs(grid, row, col - 1, visited);
        dfs(grid, row + 1, col, visited);
        dfs(grid, row, col + 1, visited);
    }

    public int numIslandsBFS(char[][] grid) {
        Queue<Pair> que = new LinkedList<>();
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        int count = 0;

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(grid[i][j] == '1' && !visited[i][j]) {
                    count++;
                    que.offer(new Pair(i, j));
                    visited[i][j] = true;

                    while(!que.isEmpty()) {
                        Pair curr = que.poll();
                        int row = curr.row;
                        int col = curr.col;

                        for(int d=0; d<4; d++) {
                            int nRow = dRow[d] + row;
                            int nCol = dCol[d] + col;

                            if(nRow >= 0 && nCol >= 0 && nRow < rows && 
                                nCol < cols && grid[nRow][nCol] == '1'
                                && !visited[nRow][nCol]
                            ) {
                                visited[nRow][nCol] = true;
                                que.offer(new Pair(nRow, nCol));
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    class Pair {
        int row, col;

        public Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}
