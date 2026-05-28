package com.shrey.dsa.graph.graph;

import java.util.*;

public class Graph {
    int V;

    List<List<Integer>> adj;

    public Graph(int V) {
        this.V = V;

        adj = new ArrayList<>();

        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public List<List<Integer>> getAdj() { 
        return adj; 
    }
    
    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}
