package com.shrey.dsa.graph.graph;

import java.util.*;

public class Articulation_pts {

    private int time = 1;

    public void dfs(
        Graph graph, 
        int node,
        int parent,
        boolean[] visited,
        int[] disc,
        int[] low,
        int[] mark,
        List<Integer> artPts
    ) {
        disc[node] = low[node] = time++;
        visited[node] = true;
        int child = 0;

        for(int neighbour: graph.getAdj().get(node)) {
            if(parent == neighbour) continue;

            if(!visited[neighbour]) {
                dfs(graph, neighbour, node, visited, disc, low, mark, artPts);

                low[node] = Math.min(low[node], low[neighbour]);

                // now if the current node / parent is articulation point
                if(parent != -1 && low[neighbour] >= disc[node]) {
                    // articulation point
                    mark[node] = 1;
                }

                child++;
            } else {
                low[node] = Math.min(low[node], disc[neighbour]);        // if neighbours already visited => take it's min value (if it is lesser)
            }
        }

        if(parent == -1 && child > 1) {     // special case for root node
            mark[node] = 1;
        }
    }

    public List<Integer> articulationPts(Graph graph) {
        List<Integer> res = new ArrayList<>();
        boolean[] visited = new boolean[graph.V];
        int[] disc = new int[graph.V];
        int[] low = new int[graph.V];
        int[] mark = new int[graph.V];

        for(int i=0; i<graph.V; i++) {
            if(!visited[i]) {
                dfs(graph, i, -1, visited, disc, low, mark, res);
            }
        }

        for(int i=0; i<graph.V; i++) {
            if(mark[i] == 1) { res.add(i); }
        }
        
        if(res.isEmpty()) res.add(-1);
        return res;
    }
    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(1, 4);
        graph.addEdge(2, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        Articulation_pts articulation = new Articulation_pts();
        System.out.println(articulation.articulationPts(graph));
    }
}
