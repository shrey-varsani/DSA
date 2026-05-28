package com.shrey.dsa.graph.graph;

import java.util.*;

class PathPair {
    int node, cost;

    public PathPair(int node, int cost) {
        this.node = node;
        this.cost = cost;
    }
}

public class NoOfWays {
    public int countPaths(int[][] roads, int n) {
        List<List<PathPair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) adj.add(new ArrayList<>());

        for(int i=0; i<roads.length; i++) {
            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            adj.get(u).add(new PathPair(v, wt));
            adj.get(v).add(new PathPair(u, wt));
        }

        PriorityQueue<PathPair> que = new PriorityQueue<>(
            (a, b) -> a.cost - b.cost
        );
        que.offer(new PathPair(0, 0));
        
        int[] dist = new int[n];
        Arrays.fill(dist, (int)(1e9));
        dist[0] = 0;

        int[] ways = new int[n];
        Arrays.fill(ways, 0);
        ways[0] = 0;

        int mod = (int)(1e9 + 7);
        while(!que.isEmpty()) {
            PathPair pair = que.poll();
            int node = pair.node;
            int cost = pair.cost;

            for(PathPair it: adj.get(node)) {
                int v = it.node;
                int wt = it.cost;

                if(cost + wt < dist[v]) {
                    // first time visiting the neighbour node
                    dist[v] = cost + wt;

                    que.offer(new PathPair(v, cost + wt));
                    ways[v] = ways[node];
                } else if(cost + wt == dist[v]) {
                    // second time vising the neighbour node
                    ways[v] = (ways[v] + ways[node]) % mod;
                }
            }
        }

        return ways[n - 1] % mod;

    }
}
