package com.shrey.dsa.graph.graph;

import java.util.*;
public class KahnAlgorithm {
    public List<Integer> topoSort(Graph graph) {
        int nodes = graph.V;
        
        List<Integer> res = new ArrayList<>();

        // count indegrees
        int[] indegree = new int[nodes + 1];
        for(int i=0; i<nodes; i++) {
            // multiple neighbours => use another loop
            for(int it: graph.getAdj().get(i)) {
                indegree[it]++;
            }
        }

        Queue<Integer> que = new LinkedList<>();
        
        for(int i=0; i<nodes; i++) {
            if(indegree[i] == 0) {
                que.offer(i);
            }
        }
        
        // proceed que
        while(!que.isEmpty()) {
            int curr = que.poll();

            res.add(curr);

            // decrease indegree of neighbours of curr
            for(int it: graph.getAdj().get(curr)) {
                indegree[it]--;

                if(indegree[it] == 0) {
                    que.offer(it);
                }
            }  
        }

        // check for the cycle
        if(res.size() != nodes) 
            throw new RuntimeException("Graph Contains Cycle!!");

        return res;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(3);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
    
        KahnAlgorithm kahn = new KahnAlgorithm();
        System.out.println(kahn.topoSort(graph));
    }
}
