package com.shrey.dsa.graph.graph;

import java.util.*;

public class PrimsAlgo {
    class Triplet {
        int wt, node;
        // int parent;

        public Triplet(int wt, int node) { //int parent) {
            this.wt = wt;
            this.node = node;
            //this.parent = parent;
        }
    }

    public int mst(int V, List<List<List<Integer>>> adj) {
        int cost = 0;
        // List<List<Integer>> mstEdges = new ArrayList<>();

        boolean[] visited = new boolean[V];
        PriorityQueue<Triplet> que = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.wt, b.wt)
        );
        que.offer(new Triplet(0, 0));       // (0, 0, -1)

        while(!que.isEmpty()) {
            Triplet triplet = que.poll();

            int dist = triplet.wt;
            int node = triplet.node;
            //int parent = triplet.parent;

            if(visited[node]) continue;

            cost += dist;
            visited[node] = true;

            // all neighbours => unvisited
            for(List<Integer> it: adj.get(node)) {
                int nei = it.get(0);
                int neiWt = it.get(1);

                if(!visited[nei]) {
                    que.offer(new Triplet(neiWt, nei));     // (neiWt, nei, node);
                }
            }
        }
        return cost;
    }
}
