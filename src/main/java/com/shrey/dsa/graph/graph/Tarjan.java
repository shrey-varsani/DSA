package com.shrey.dsa.graph.graph;

import java.util.*;

public class Tarjan {

    private int time = 1;
    public void dfs(
        Graph graph, 
        int src,
        int parent,
        int[] disc,
        int[] low,
        boolean[] visited,
        List<List<Integer>> bridges
    ) {
        visited[src] = true;
        disc[src] = low[src] = ++time;

        // do dfs for disc and low 
        for(int neighbour: graph.getAdj().get(src)) {
            if(neighbour == parent) continue;

            if(!visited[neighbour]) {
                dfs(graph, neighbour, src, disc, low, visited, bridges);

                low[src] = Math.min(low[src], low[neighbour]);

                // now check for bridge
                if(disc[src] < low[neighbour]) {
                    bridges.add(Arrays.asList(src, neighbour));
                }
            } else {

                // back edge -> update low  (since we're using 
                //  recursion)
                low[src] = Math.min(disc[neighbour], low[src]);
            }
        }
    }

    public List<List<Integer>> findBridges(Graph graph) {
        boolean[] visited = new boolean[graph.V];
        int[] disc = new int[graph.V];
        int[] low = new int[graph.V];

        List<List<Integer>> bridges = new ArrayList<>();
        for(int i=0; i<graph.V; i++) {
            if(!visited[i]) {
                dfs(graph, i, -1, disc, low, visited, bridges);
            }
        }

        return bridges;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(1, 0);
        graph.addEdge(1, 2);
        graph.addEdge(2, 1);
        graph.addEdge(2, 0);
        graph.addEdge(0, 2);

        graph.addEdge(1, 3);
        graph.addEdge(3, 1);
        graph.addEdge(3, 4);
        graph.addEdge(4, 3);

        Tarjan obj = new Tarjan();
        List<List<Integer>> bridges = obj.findBridges(graph);

        System.out.println("Bridges");
        for(List<Integer> bridge: bridges) {
            System.out.println(bridge.get(0) + " -> " + 
                                bridge.get(1));
        }
    }
}
