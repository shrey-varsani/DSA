package com.shrey.dsa.graph.graph;

import java.util.*;

public class WeightedGraph {
    int V;

    private List<List<DijkstraPair>> adj;

    public WeightedGraph(int V) {
        this.V = V;

        adj = new ArrayList<>();

        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int wt) {
        adj.get(u).add(new DijkstraPair(v, wt));
    }

    public List<List<DijkstraPair>> getAdj() { 
        return adj;
    }
}
