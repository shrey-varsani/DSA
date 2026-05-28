package com.shrey.dsa.graph.graph;

import java.util.*;

public class Shortest_distance_unit_weight {

    // bfs 
    public int[] shortest_from_src_unit_dist(int[][] edges, int src, int V) {
        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        Queue<Integer> que = new LinkedList<>();
        dist[src]= 0;
        que.offer(src);

        while(!que.isEmpty()) {
            int node = que.poll();

            for(int it: adj.get(node)) {
                if(dist[it] == -1) {
                    dist[it] = dist[node] + 1;
                    que.offer(it);
                }
            }
        }

        return dist;
    }
    
}