package com.shrey.dsa.graph.graph;

public class SmallestNoOfCities {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist = new int[n][n];
        int INF = (int)(1e9);

        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(i == j) dist[i][j] = 0;

                else dist[i][j] = INF;
            }
        }

        for(int[] e: edges) {
            int u = e[0], v = e[1], wt = e[2];
            dist[u][v] = wt;
            dist[v][u] = wt;
        }

        for(int k=0; k<n; k++) {
            for(int i=0; i<n; i++) {
                for(int j=0; j<n; j++) {
                    if(dist[i][k] == INF || dist[k][j] == INF) continue;

                    if(dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        int city = -1, minCnt = INF;
        for(int i=0; i<n; i++) {
            int cnt = 0;

            for(int j=0; j<n; j++) {
                if(i != j && dist[i][j] <= distanceThreshold) {
                    cnt++;
                }
            }

            if(cnt <= minCnt) {
                minCnt = cnt;
                city = i;
            }
        }

        return city;
    }
}
