package com.shrey.dsa.graph.graph;

import java.util.*;

class OrangeState {
    int row, col, time;

    public OrangeState(int r, int c, int t) {
        this.row = r;
        this.col = c;
        this.time = t;
    }
}

public class RottenOranges {
    public int orangesRotting(int[][] grid) {

        // do bfs traversal
        // use que
        Queue<OrangeState> que = new LinkedList<>();

        int len = grid.length;
        int[][] visited = new int[len][grid[0].length];
        // convert 1 -> 2
        // fresh to rotan
        int cntFresh = 0;
        
        for(int i=0; i<len; i++) {
            for(int j=0; j<grid[i].length; j++) {
                if(grid[i][j] == 2) {
                    visited[i][j] = 2;      // got valid number
                    // assign in que
                    que.offer(new OrangeState(i, j, 0));       // first traversal 
                                // checking for staring values
                                // so the time -> 0
                } else {
                    visited[i][j] = 0;      // remaining in visiting
                }

                if(grid[i][j] == 1) cntFresh++;     // no of oranges to be rotaned
            }
        }

        int[] rowD = {-1, 0, 1, 0};     // row difference
        int[] colD = {0, -1, 0, 1};    // column difference
        int tm = 0;
        int cnt = 0;

        while(!que.isEmpty()) {
                OrangeState currPair = que.poll();
                int currRow = currPair.row;
                int currCol = currPair.col;
                int currTime = currPair.time;

                tm = Math.max(currTime, tm);

                // four directions check
                for(int i=0; i<4; i++) {
                    int nRow = currRow + rowD[i];
                    int nCol = currCol + colD[i];

                    if(nRow >= 0 && nRow < len &&
                       nCol < grid[0].length && nCol >= 0 &&
                       visited[nRow][nCol] != 2 && grid[nRow][nCol] == 1
                    ) {
                        que.add(new OrangeState(nRow, nCol, currTime + 1));       // Just rotan now 
                        visited[nRow][nCol] = 2;    // visit after done rotan
                        cnt++;      // no of oranges have rotaned
                    }
                }
        }

        if(cnt != cntFresh) return -1;
        return tm;
    }
}
