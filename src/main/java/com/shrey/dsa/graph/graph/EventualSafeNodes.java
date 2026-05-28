package com.shrey.dsa.graph.graph;

import java.util.*;
public class EventualSafeNodes {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        // outdegree == 0 => terminal node
        // node whose all possible paths ended up with reaching teminal node is safe node

        // all safe nodes are terminal nodes

        // reverse the graph
        List<List<Integer>> reverese = new ArrayList<>();
        for(int i=0; i<graph.length; i++) reverese.add(new ArrayList<>());

        int V = graph.length;
        int[] degree = new int[V];
        for(int i=0; i<graph.length; i++) {
            for(int it: graph[i]) {
                degree[it]++;
            }   
        }

        List<Integer> res = new ArrayList<>();
        Queue<Integer> que = new LinkedList<>();

        boolean[] safe = new boolean[V];
        for(int i=0; i<V; i++) {
            if(degree[i] == 0) que.offer(i);
        }

        while(!que.isEmpty()) {
            int curr = que.poll();

            safe[curr] = true;
            for(int it: reverese.get(curr)) {
                degree[it]--;

                if(degree[it] == 0) que.offer(it);
            }
        }

        for(int i=0; i<V; i++) {
            if(safe[i]) res.add(i);
        }

        return res;
    }
}
