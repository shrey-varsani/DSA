package com.shrey.dsa.graph.graph;

import java.util.*;

public class Course_schedule2 {
    public int[] findOrder(int[][] prerequisites, int V) {
        int[] res = new int[V];
        int idx = 0;

        List<Integer> list = new ArrayList<>();

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<V; i++) adj.add(new ArrayList<>());

        for(int i=0; i<prerequisites.length; i++) {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int[] indegree = new int[V];
        for(int i=0; i<V; i++) {
            for(int it: adj.get(i)) indegree[it]++;
        }

        Queue<Integer> que = new LinkedList<>();
        for(int i=0; i<V; i++) {
            if(indegree[i] == 0) que.offer(i);
        }

        while(!que.isEmpty()) {
            int curr = que.poll();
            res[idx++] = curr;
            list.add(curr);

            for(int it: adj.get(curr)) {
                indegree[it]--;

                if(indegree[it] == 0) que.offer(it);
            }
        }

        return (list.size() != V) ? new int[]{} : res;
    }
}
