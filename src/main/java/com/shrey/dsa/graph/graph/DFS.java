package com.shrey.dsa.graph.graph;

public class DFS {
    public void dfs(int src, Graph graph) {
        dfsHelper(src, new boolean[graph.V], graph);
    }

    public void dfsHelper(int src, boolean[] visited, Graph graph) {
        visited[src] = true;

        System.out.print(src + " ");
        for(int neighbour: graph.getAdj().get(src)) {
            if(!visited[neighbour]) {
                dfsHelper(neighbour, visited, graph);
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(4,5);

        DFS dfs = new DFS();
        dfs.dfs(0, graph);
    }
}
