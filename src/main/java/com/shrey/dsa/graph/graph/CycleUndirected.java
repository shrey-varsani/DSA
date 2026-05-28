package com.shrey.dsa.graph.graph;

import java.util.*;
public class CycleUndirected {
    // dfs => To track the cycle

    public boolean dfs(int curr, boolean[] visited, int parent, Graph graph) {
        visited[curr] = true;

        for(int neighbour: graph.getAdj().get(curr)) {
            if(!visited[neighbour]) {
                boolean hasCycleInNextCall = dfs(neighbour, visited, curr, graph);
                if(hasCycleInNextCall) return true;
            } else if(visited[neighbour] && neighbour != parent) {
                return true;    // found back-edge
            }
        }
        return true;
    }

    public boolean bfs(int curr, boolean[] visited, Graph graph) {

        // level order => Use que
        // store parent, curr node and during the traversal
        // if the current node is already in the que and visited then
        // it must be cycle
        Queue<int[]> que = new LinkedList<>();
        que.add(new int[]{curr, -1});       // parent of starting node => by defalut -1

        while(!que.isEmpty()) {
            int[] pair = que.poll();

            int currNode = pair[0];
            int currParent = pair[1];

            for(int neighbour: graph.getAdj().get(currNode)) {
                if(!visited[neighbour]) {
                    visited[neighbour] = true;
                    que.offer(new int[] {neighbour, currNode});
                } else if(neighbour != currParent) {    // Visited by some node
                    return true;
                }
            }
        }
        
        return false;
    }

    boolean hasCycle(Graph graph) {
        boolean[] visited = new boolean[graph.V];
        Arrays.fill(visited, false);

        for(int i=0; i<graph.V; i++) {
            if(!visited[i]) {
                boolean hasCycle = bfs(i, visited, graph);
                if(hasCycle) return true; 
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(3);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(1, 0);
        graph.addEdge(2, 0);
        graph.addEdge(2, 1);

        CycleUndirected cycle = new CycleUndirected();
        
        System.out.println(cycle.hasCycle(graph));
    }
}
