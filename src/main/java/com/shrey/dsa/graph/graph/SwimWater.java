package com.shrey.dsa.graph.graph;

import java.util.PriorityQueue;

public class SwimWater {
    /*
    Important misconception to kill 

    You are not summing values
    You are not minimizing path length
    You are not minimizing total cost

     You are minimizing the maximum cell value you must step on
    */

     public int swimInWater(int[][] grid) {
        // We are minimizing the maximum height encountered along the chosen path.

        int n = grid.length;

        
        PriorityQueue<Triplet> que = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.dist, b.dist)
        );

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};

        boolean[][] visited = new boolean[n][n];

        que.offer(new Triplet(0, 0, grid[0][0]));
        while(!que.isEmpty()) {
            Triplet triplet = que.poll();
            int r = triplet.row;
            int c = triplet.col;
            int t = triplet.dist;

            if(visited[r][c]) continue;
            visited[r][c] = true;

            if(r == n-1 && c == n-1) return t;

            // four directions check
            for(int i=0; i<4; i++) {
                int nRow = dRow[i] + r;
                int nCol = dCol[i] + c;

                if(
                    nRow >= 0 && nCol >= 0 && nRow < n && nCol < n
                    && !visited[nRow][nCol]
                ) {
                    que.offer(
                        new Triplet(
                            nRow,
                            nCol,
                            Math.max(grid[nRow][nCol], t) // imp
                        )
                    );
                }
            }
        }

        return -1;
    }

    class Triplet {
        int row, col, dist;

        // dist can be taken as time t too.

        public Triplet(int row, int col, int dist) {
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }

    // public int swimInWaterBS(int[][] grid) {
    //     int n = grid.length;

    //     int ans = 0;

    //     int start = 0, end = n * n - 1;
    //     while (start <= end) {
    //         int mid = start + ( end - start ) / 2;

    //         if(canReach(grid, mid)) {
    //             ans = mid;
    //             end = mid - 1;
    //         } else 
    //             start = mid + 1;
    //     }

    //     return ans;
    // }
}
