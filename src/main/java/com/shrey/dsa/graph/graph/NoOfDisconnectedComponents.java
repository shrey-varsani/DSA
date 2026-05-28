package com.shrey.dsa.graph.graph;

import java.util.LinkedList;
import java.util.*;

class GridPair {
    int row, col;
    public GridPair(int r, int c) {
        this.row = r;
        this.col = c;
    }
}
public class NoOfDisconnectedComponents {
    // every time we start new dfs in the graph
    // increment of pointer => that denotes the no of disconnected
    //                         components

    public void dfs(Graph graph, int src, boolean[] visited) {
        visited[src] = true;

        for(int neighbour: graph.getAdj().get(src)) {
            if(!visited[neighbour]) {
                dfs(graph, neighbour, visited);
            }
        }
    }
    public int disconnectedComponents(Graph graph) {
        boolean[] visited = new boolean[graph.V];
        int count = 0;

        for(int i=0; i<graph.V; i++) {
            if(!visited[i]) {
                dfs(graph, i, visited);
                count++;
            }
        }

        return count;
    }

    public void bfs(Graph graph, int src, boolean[] visited) {
        visited[src] = true;
        Queue<Integer> que = new LinkedList<>();
        que.offer(src);

        while (!que.isEmpty()) {
            int curr = que.poll();

            for(int neighbour: graph.getAdj().get(curr)) {
                if(!visited[neighbour]) {
                    visited[neighbour] = true;
                    que.offer(neighbour);
                }
            }
        }
    }

    public int noOfIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // 1 -> Island and 0 -> Water
        // find the no of group 1's in all directions(8 directions) together

        // count the no of graphs
        // do dfs or bfs
        // do till we got 0 in every direction => count as 1  or find according level wise like rotan oranges problem

        int cnt = 0;
        int[][] visited = new int[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(visited[i][j] == 0 &&  grid[i][j] == '1') {
                    cnt++;
                    bfsIslands(grid, i, j, visited);
                } 
            }
        }

        return cnt;
    }

    public void bfsIslands(char[][] grid, int row, int col, int[][] visited) {
        visited[row][col] = 1;
        Queue<GridPair> que = new LinkedList<>();

        que.offer(new GridPair(row, col));
        int rows = grid.length;
        int cols = grid[0].length;

        while(!que.isEmpty()) {
            // push neighbours
            // que contains pair
            GridPair currPair = que.poll();
            int currRow = currPair.row;
            int currCol = currPair.col;

            // check for eight directions and conditions
            for(int Drow=-1; Drow<=1; Drow++) {     // 3 times
                for(int DCol=-1; DCol<=1; DCol++) {     // 3 times 
                    int nRow = currRow + Drow;
                    int nCol = currCol + DCol;

                    // total 8 times not 9 (3 * 3) as for one case => (0, 0) => we will check for the current element
                    // which is already marked as visited
                    if(nRow <= rows && nCol <= cols && nRow >= 0 && nCol >= 0 &&
                        grid[nRow][nCol] == '1' && visited[nRow][nCol] != 1
                    ) {
                        // do bfs
                        // first visit and then add in que
                        visited[nRow][nCol] = 1;
                        que.offer(new GridPair(nRow, nCol));
                    }
                }
            }
        }

        // TC => O(N ^ 2) + ((N ^ 2) * 8) => O(N ^ 2)
        // SC => O(N ^ 2) + O(N ^ 2) => O(N ^ 2) one for visited array and second one for queue
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);

        graph.addEdge(0, 1);
        graph.addEdge(1, 2);

        graph.addEdge(3, 4);

        // node 5 is isolated

        NoOfDisconnectedComponents components = new NoOfDisconnectedComponents();
        System.out.println(components.disconnectedComponents(graph));
    }
}
