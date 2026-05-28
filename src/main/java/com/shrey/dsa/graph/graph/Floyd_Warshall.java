package com.shrey.dsa.graph.graph;

public class Floyd_Warshall {
    public void findMinDist(int[][] edge) {
        int length = edge.length;

        for(int i=0; i<length; i++) {
            for(int j=0; j<length; j++) {
                if(edge[i][j] == -1) {
                    edge[i][j] = (int)(1e9);
                }

                if(i == j) edge[i][j] = 0;
            }
        }

        for(int k=0; k<length; k++) {
            for(int i=0; i<length; i++) {
                for(int j=0; j<length; j++) {
                    if(edge[i][k] == (int)(1e9) || edge[k][j] == (int)(1e9)) continue;

                    if(edge[i][k] + edge[k][j] < edge[i][j]) {
                        edge[i][j] = edge[i][k] + edge[k][j];
                    }
                }
            }
        }

        // find negative cycle
        for(int i=0; i<length; i++) {
            if(edge[i][i] < 0) {
                System.out.println("Negative Cycle Exists");
                return;
            }
        }

        for(int i=0; i<length; i++) {
            for(int j=0; j<length; j++) {
                if(edge[i][j] == (int)(1e9)) {
                    edge[i][j] = -1;
                }
            }
        }
    }
}
