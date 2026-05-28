package com.shrey.dsa.graph.graph;

public class CycleDirected {

    public boolean dfs(boolean[] visited, boolean[] inRecurPath, int curr, Graph graph) {
        visited[curr] = true;
        inRecurPath[curr] = true;

        for(int neighbour: graph.getAdj().get(curr)) {
            if(inRecurPath[neighbour]) return true;
            else if(!visited[neighbour]) {
                dfs(visited, inRecurPath, neighbour, graph);
            }
        }

        inRecurPath[curr] = false;
        return false;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(4);
        graph.addEdge(0, 2);
        graph.addEdge(1, 0);
        graph.addEdge(2, 3);
        graph.addEdge(3, 0);

        CycleDirected cycle = new CycleDirected();
        System.out.println(cycle.dfs(new boolean[4], new boolean[4], 0, graph));
    }
}
