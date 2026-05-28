package com.shrey.dsa.graph.graph;

import java.util.*;
public class TopologicalSort {
    // use stack
    // we will print src node first and then print it's neighbours

    // so first visit all neighbours to keep track of them
    // then visit src at the end
    // put it on the top of the stack

    // just pop src first and then take other remaining elements 
    // print with storing in array or in arraylist

    public void topoSort(
        int src, 
        boolean[] visited, 
        Graph graph,
        Stack<Integer> stk
    ) {
        // we are traversing on all neighbours -> do dfs

        visited[src] = true;

        for(int neighbour: graph.getAdj().get(src)) {
            if(!visited[neighbour]) {
                topoSort(neighbour, visited, graph, stk);
            }
        }

        stk.push(src);
    }    

    public void getTopoSort(Graph graph) {
        Stack<Integer> stk = new Stack<>();
        boolean[] visited = new boolean[graph.V];
        for(int i=0; i<graph.V; i++) {
            if(!visited[i]) {
                topoSort(i, visited, graph, stk);
            }
        }

        while(!stk.isEmpty()) {
            System.out.print(stk.pop() + " ");
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);
        graph.addEdge(4, 5);

        new TopologicalSort().getTopoSort(graph);
    }
}
