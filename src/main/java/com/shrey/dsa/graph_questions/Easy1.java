package com.shrey.dsa.graph_questions;

import java.util.*;
/*

2. BFS/DFS Implementation

BFS traversal of a graph

DFS traversal of a graph

Find if a path exists between two nodes (using BFS or DFS)

3. Connected Components

Count connected components in an undirected graph.

Check if a graph is connected.

4. Cycle Detection

Detect cycle in an undirected graph.

Detect cycle in a directed graph (using DFS recursion stack).
 */
public class Easy1 {

    public void dfsEdges(int[][] edges, boolean[] visited, int curr) {
        visited[curr] = true;
        System.out.print(curr + " ");
        
        for(int i=0; i<edges.length; i++) {
            // edge => from u to v

            // u => curr
            if(edges[i][0] == curr) {
                // go to dest
                int v = edges[i][1];
                if(!visited[v]) {   // no dfs for this dest. node v
                    dfsEdges(edges, visited, v);
                }
            }
        }
    }

    public void dfsAdj(int[][] adj, int curr, boolean[] visited) {
        visited[curr] = true;
        System.out.print(curr + " ");

        // passing every row to check
        for(int i=0; i<adj.length; i++) {
            // if 1 => edge exists between u and v

            // i => u
            if(adj[curr][i] == 1 && !visited[i]) {
                dfsAdj(adj, i, visited);
            }
        }
    }
    public static void main(String[] args) {
        // Create adjacency list from given edges.
        int[][] edges = {
            {5, 6},
            {0, 1},
            {0, 2},
            {1, 2},
            {1, 3},
            {2, 4},
            {3, 4},

        };

        int V = 7;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<V; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        System.out.println(adj);

        //Create adjacency matrix from given edges.
        int[][] adjMatrix = new int[V][];
        for(int i=0; i<V; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adjMatrix[u][v] = 1;
            adjMatrix[v][u] = 1;
        }
    }
}
