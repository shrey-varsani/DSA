package com.shrey.dsa.graph.graph;

import java.util.*;

class MazeTuple {
    int dist, x, y;
    public MazeTuple(int d, int x, int y) {
        this.dist = d;
        this.x = x;
        this.y = y;
    }
}
public class ShortestPath_in_BinaryMaze {
    public int findShortest(
        int[][] maze, 
        int[] start, int[] dest
    ) {
        if(start[0] == dest[0] && start[1] == dest[1]) return 0;

        int rows = maze.length;
        int cols = maze[0].length;

        int[][] dist = new int[rows][cols];
        for(int i=0; i<dist.length; i++) {
            Arrays.fill(dist[i], (int)(1e9));
        }
        
        Queue<MazeTuple> que = new LinkedList<>();
        que.offer(new MazeTuple(0, start[0], start[1]));

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};
        while (!que.isEmpty()) {
            MazeTuple tuple = que.poll();

            int d = tuple.dist;
            int r = tuple.x;
            int c = tuple.y;

            for(int i=0; i<4; i++) {
                int nRow = dRow[i] + r;
                int nCol = dCol[i] + c;

                if(nRow >= 0 && nCol >= 0 && nRow < rows && nCol < cols 
                    && maze[nRow][nCol] == 1 && d + 1 < dist[nRow][nCol]
                    // d => dist[node]  => here tuple has dist[node]
                    // 1 => wt => always 1 in this question
                ) {
                    dist[nRow][nCol] = d + 1;
                    if(nRow == dest[0] && nCol == dest[1]) {
                        return d + 1;
                    }

                    que.offer(new MazeTuple(1 + d, nRow, nCol));
                }
            }
        }

        return -1;
    }
}

