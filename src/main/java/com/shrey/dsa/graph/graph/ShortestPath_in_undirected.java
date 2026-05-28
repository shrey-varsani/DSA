package com.shrey.dsa.graph.graph;

import java.util.*;
public class ShortestPath_in_undirected {
    // print path 
    // keep track of parent of the current node 

    // memoization 
    // parent[]

    public List<Integer> printPath(int V, int dest, int[][] edges, int src) {
        List<List<UndirectedPair>> adj = new ArrayList<>();
        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<UndirectedPair>());
        }
        // convert edges into adj list
        // for(int i=0; i<edges.length; i++) {
        //     int u = edges[i][0];
        //     int v = edges[i][1];
        //     int wt = edges[i][2];

        //     adj.get(u).add(new Pair(v, wt));
        //     adj.get(v).add(new Pair(u, wt));
        // }

        for(int[] edge: edges) {
            int u = edge[0], v = edge[1], wt = edge[2];

            adj.get(u).add(new UndirectedPair(v, wt));
            adj.get(v).add(new UndirectedPair(u, wt));
        }

        int[] dist = new int[V];
        Arrays.fill(dist, (int)(1e9));
        dist[src] = 0;

        int[] parent = new int[V];
        Arrays.fill(parent, -1);
        // for(int i=0; i<parent.length; i++) {
        //     parent[i] = i;
        // }

        PriorityQueue<UndirectedPair> que = new PriorityQueue<>();
        que.offer(new UndirectedPair(src, 0));

        while (!que.isEmpty()) {
            UndirectedPair pair = que.poll();
            int node = pair.node;

            if(pair.dist > dist[node]) continue;

            for(UndirectedPair it: adj.get(node)) {
                int neighNode = it.node;
                int neighDist = it.dist;

                int newDist = dist[node] + neighDist;
                if(newDist < dist[neighNode]){
                    dist[neighNode] = newDist;
                    parent[neighNode] = node;
                    que.offer(new UndirectedPair(neighNode, dist[neighNode]));
                }
            }
        }

        if(dist[dest] == (int)(1e9)) {
            return new ArrayList<>();
        }

        List<Integer> path = new ArrayList<>();
        int curr = dest;
        while(curr != src) {
            path.add(curr);
            curr = parent[curr];
        }

        path.add(src);

        Collections.reverse(path);
        return path;
    }
}

class UndirectedPair implements Comparable<UndirectedPair> {
    int node, dist;

    public UndirectedPair(int n, int d) {
        this.node = n;
        this.dist = d;
    }

    @Override
    public int compareTo(UndirectedPair other) {
        return this.dist - other.dist;
    }
}
