package com.shrey.dsa.graph.graph;

import java.util.*;
public class Course_schedule {
    public boolean canFinish(int V, int[][] prerequisites) {

        List<List<Integer>> adj = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        for(int i=0; i<V; i++) adj.add(new ArrayList<>());

        for(int i=0; i<prerequisites.length; i++) {
            adj.get(prerequisites[i][0]).add(prerequisites[i][1]);      // add edge => directed graph
        }

        // topo sort 
        int[] indegree = new int[V];
        for(int i=0; i<V; i++) {
            // check indegree and put in indegree[]
            for(int it: adj.get(i)) {       // it => kind of no of neighbours
                indegree[it]++;
            }
        }

        Queue<Integer> que = new LinkedList<>();
        // put nodes of indegree 0 in que
        for(int i=0; i<V; i++) {
            if(indegree[i] == 0) que.offer(i);
        }

        while(!que.isEmpty()) {
            int curr = que.poll();
            list.add(curr);

            // reduce indegree of curr's neihbours for curr
            for(int it: adj.get(curr)) {
                indegree[it]--;

                if(indegree[it] == 0) que.offer(it);
            }
        }

        if(list.size() != V) return false;
        return true;
    }

    public static void main(String[] args) {
        int[][] prerequisites = {{1, 0}, {2, 1}};
        Course_schedule schedule = new Course_schedule();
        System.out.println(schedule.canFinish(3, prerequisites));
    }
}
