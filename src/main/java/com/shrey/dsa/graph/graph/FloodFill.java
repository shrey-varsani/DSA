package com.shrey.dsa.graph.graph;

public class FloodFill {

    // we can do bfs also
    public void dfs(int[][] image, int[][] res, int currRow, int currCol, int newColor, int currColor) {
        // as it is not required to fill all in lowest time 
        // just fill all neighbours with dfs

        // newColor => related to res
        // currColor => related to res 
        // image => track the currColor in image[][] and then change according to in res[][]

        res[currRow][currCol] = newColor;       // to change the matrix
        int rows = image.length;
        int cols = image[0].length;

        // check for all neighbours
        // all 4 directions
        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, -1, 0, 1};
        for(int i=0; i<4; i++) {
            int nRow = currRow + dRow[i];
            int nCol = currCol + dCol[i];

            if(nRow < rows && nRow >= 0 && nCol < cols && nCol >= 0 && 
                // two conditions => check for the same value and check for the visited or not 
                image[nRow][nCol] == currColor && res[nRow][nCol] != newColor
            ) {
                dfs(image, res, nRow, nCol, newColor, currColor);
            }
        }
    }
    public int[][] floodImage(int[][] image, int sr, int sc, int newColor) {
        // image => Given image => Grid
        int initColor = image[sr][sc];
        int[][] res = image;        // to return answer 
        // image => to track the visited or colored nodes

        dfs(image, res, sr, sc, newColor, initColor);
        return res;

    }
    public static void main(String[] args) {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int[][] res = new FloodFill().floodImage(image, 1, 0, 3);
        for(int[] row: res) {
            for(int i: row) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
