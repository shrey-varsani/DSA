package com.shrey.dsa.graph.graph;

import java.util.*;

public class PathWithMinEffort {

    class Tuple {
        int r, c, cost;

        public Tuple(int r, int c, int cost) {
            this.r = r;
            this.c = c;
            this.cost = cost;
        }
    }
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        PriorityQueue<Tuple> que = new PriorityQueue<>(
            (a, b) -> a.cost - b.cost
        );
        que.offer(new Tuple(0, 0, 0));

        int[][] dist = new int[rows][cols];
        for(int i=0; i<rows; i++) Arrays.fill(dist[i], Integer.MAX_VALUE);
        dist[0][0] = 0;

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};

        while (!que.isEmpty()) {
            Tuple tuple = que.poll();

            int row = tuple.r;
            int col = tuple.c;
            int diff = tuple.cost;

            if(row == rows - 1 && col == cols - 1) return diff;

            for(int i=0; i<4; i++) {
                int nRow = dRow[i] + row;
                int nCol = dCol[i] + col;

                if(nRow >= 0 && nRow < rows && nCol < cols && nCol >= 0) {
                    int effort = Math.max(diff, Math.abs(heights[nRow][nCol] - heights[row][col]));

                    if(effort < dist[nRow][nCol]) {
                        dist[nRow][nCol] = effort;

                        que.offer(new Tuple(nRow, nCol, effort));
                    }
                }
            }
        }

        return 0;
    } 
}

