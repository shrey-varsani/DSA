package com.shrey.dsa.graph.graph;

import java.util.*;
public class NetworkDelayTime {
    //Network Delay Time is solved using Dijkstra with 0-based indexing, 
    // and the answer is the maximum shortest distance if all nodes are reachable.
    class Pair {
        int v, cost;

        public Pair(int v, int cost) {
            this.v = v;
            this.cost = cost;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        k = k - 1;
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<times.length; i++) {
            int u = times[i][0] - 1;
            int v = times[i][1] - 1;
            int cost = times[i][2];

            adj.get(u).add(new Pair(v, cost));
        }

        PriorityQueue<Pair> que = new PriorityQueue<>(
            (a, b) -> a.cost - b.cost
        );

        que.offer(new Pair(k, 0));

        int[] dist = new int[n];
        Arrays.fill(dist, (int)(1e9));
        dist[k] = 0;

        while(!que.isEmpty()) {
            Pair pair = que.poll();

            int node = pair.v;
            int cost = pair.cost;

            // skip outdated entry in que
            if(cost > dist[node]) continue;

            for(Pair it: adj.get(node)) {
                int v = it.v;
                int wt = it.cost;

                if(cost + wt < dist[v]) {
                    dist[v] = cost + wt;

                    que.offer(new Pair(v, cost + wt));
                }
            }
        }

        int res = 0;
        for(int i=0; i<dist.length; i++) {
            if(dist[i] == (int)(1e9)) return -1;
            res = Math.max(res, dist[i]);
        }

        return res;
    } 

    public static void main(String[] args) {
        int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
        int n = 4, k = 2;
        NetworkDelayTime delayTime = new NetworkDelayTime();
        System.out.println(delayTime.networkDelayTime(times, n, k));
    }
}

