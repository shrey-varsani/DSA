package com.shrey.dsa.graph.graph;

import java.util.*;

public class KosarajuAlgo {
    // find all SCCs 
    // all SCCs are connected

    // remove their edges and print them

    // to remove the edges: reverse the edge that connectes them
    // that means we have to reverse the graph

    public int printSCCs(List<List<Integer>> graph, int V) {
        boolean[] visited = new boolean[V];
        Stack<Integer> stk = new Stack<>();
        for(int i=0; i<V; i++) {
            if(!visited[i]) {
                dfs(i, visited, graph, stk);
            }
        }

        List<List<Integer>> revGraph = new ArrayList<>();
        for(int i=0; i<V; i++) {
            revGraph.add(new ArrayList<>());
        }

        for(int i=0; i<V; i++) {
            visited[i] = false;
            for(int it: graph.get(i)) {
                revGraph.get(it).add(i);
            }
        }

        int scc = 0;
        while(!stk.isEmpty()) {
            // top of stack => first in SCC 
            int node = stk.pop();
            if(!visited[node]) {
                scc++;
                dfs3(node, visited, revGraph);
            }
        }

        return scc;
    }

    public void dfs(int node, boolean[] visited,
        List<List<Integer>> adj,
        Stack<Integer> stk
    ) {
        visited[node] = true;
        for(int it: adj.get(node)) {
            if(!visited[it]) dfs(it, visited, adj, stk);
        }

        // after all neighbours (-> it) are pushed in stack
        // push current node in stack
        stk.push(node);
    }

    public void dfs3(int node, boolean[] visited, List<List<Integer>> graph) {
        visited[node] = true;

        for(int it: graph.get(node)) {
            if(!visited[it]) {
                dfs3(it, visited, graph);
            }
        }
    }
}
