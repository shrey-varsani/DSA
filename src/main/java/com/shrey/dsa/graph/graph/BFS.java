package com.shrey.dsa.graph.graph;

import java.util.*;

public class BFS {

    public void bfs(Graph graph, int src) {
        Queue<Integer> que = new LinkedList<>();

        boolean[] visited = new boolean[graph.V];
        visited[src] = true;
        que.offer(src);
        
        while(!que.isEmpty()) {
            int currNode = que.poll();
            System.out.print(currNode + " ");

            for(int neighbour: graph.getAdj().get(currNode)) {
                if(!visited[neighbour]) {
                    visited[neighbour] = true;
                    que.offer(neighbour);
                }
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

        BFS bfs = new BFS();
        bfs.bfs(graph, 0);
    }
}
