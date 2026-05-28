package com.shrey.dsa.graph.graph;

import java.util.*;

class DSU {
    List<Integer> parent = new ArrayList<>();
    List<Integer> rank = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    
    public DSU(int n) {
        for(int i=0; i<=n; i++) {
            rank.add(0);
            parent.add(i);
        }
    }

    public int findUParent(int node) {
        if(parent.get(node) == node) return node;

        int par = findUParent(node);
        parent.set(node, par);

        return parent.get(node);
    }

    public void unionByRank(int u, int v) {
        int up_u = findUParent(u);
        int up_v = findUParent(v);

        if(up_u == up_v) return;

        if(rank.get(up_v) > rank.get(up_u)) {
            parent.set(up_u, up_v);
        } else if(rank.get(up_v) < rank.get(up_u)) {
            parent.set(up_v, up_u);
        } else {
            parent.set(up_v, up_u);
            rank.set(up_u, rank.get(up_u) + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int up_u = findUParent(u);
        int up_v = findUParent(v);

        if(up_u == up_v) return;

        if(size.get(up_v) > size.get(up_u)) {
            parent.set(up_u, up_v);
            size.set(up_v, size.get(up_v) + size.get(up_u));
        } else {
            parent.set(up_v, up_u);
            size.set(up_u, size.get(up_v) + size.get(up_u));
        }
    }
}
public class KrushkalAlgo {
    // use DSU as we are moving over edges => check if they make cycle or not 
    // to verify the cycle => check if two nodes are from same component or not => for that Use DSU 

    class Edge implements Comparable<Edge> {
        int src, dest, wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

        public int compareTo(Edge other) {
            return this.wt - other.wt;
        }
    }

     static int spanningTree(int V, 
        int[][] edge
     ) {

        // sort edges 
        Arrays.sort(edge, (a, b) -> a[2] - b[2]);

        int mstCost = 0;
        int usedEdges = 0;
        DSU set = new DSU(V);

        for(int[] e: edge) {
            int u = e[0], v = e[1], wt = e[2];

            if(set.findUParent(u) != set.findUParent(v)) {
                mstCost += wt;
                usedEdges++;
                set.unionByRank(u, V);
            }

            if(usedEdges == V - 1) break;
        }

        return mstCost;
     }
}
