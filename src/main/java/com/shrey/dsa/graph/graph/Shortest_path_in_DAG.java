package com.shrey.dsa.graph.graph;

import java.util.*;

class DagPair {
    int node, wt;

    public DagPair(int n, int w) {
        this.node = n;
        this.wt = w;
    }
}
public class Shortest_path_in_DAG {
    public int[] findShortest(int[][] edges, int N, int M) {
        // N -> nodes
        // M -> edges

        List<List<DagPair>> adj = new ArrayList<>();
        for(int i=0; i<N; i++) adj.add(new ArrayList<DagPair>());

        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            adj.get(u).add(new DagPair(v, wt));
        }

        // topo sort => dfs
        boolean[] visited = new boolean[N];
        Stack<Integer> stk = new Stack<>();
        for(int i=0; i<N; i++) {
            if(!visited[i]) {
                dfs(visited, i, adj, stk);
            }
        }

        // do dijsktra => bfs

        int[] dist = new int[N];
        Arrays.fill(dist, (int)(1e9));
        dist[0] = 0;
        while(!stk.isEmpty()) {
            int node = stk.pop();

            // relaxation
            for(DagPair it: adj.get(node)) {
                int wt = it.wt;
                int neighNode = it.node;

                if(dist[node] == (int)(1e9)) continue;

                int newDist = dist[node] + wt;
                if(newDist < dist[neighNode]) {
                    dist[neighNode] = newDist;
                }
            }
        }

        for(int i=0; i<N; i++) {
            if(dist[i] == (int)(1e9)) dist[i] = -1;
        }

        return dist;
    }

    public void dfs(boolean[] visited, int curr, List<List<DagPair>> adj, Stack<Integer> stk) {
        visited[curr] = true;

        for(DagPair it: adj.get(curr)) {
            // find neighbour node in each pair
            int v = it.node;
            if(!visited[v]) {
                dfs(visited, v, adj, stk);
            }
        }

        stk.push(curr);
    }
}
