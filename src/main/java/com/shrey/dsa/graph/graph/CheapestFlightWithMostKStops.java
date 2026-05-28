package com.shrey.dsa.graph.graph;

import java.util.*;

class Pair {
    int dest, cost;

    public Pair(int d, int c) {
        this.dest = d;
        this.cost = c;
    }
}

class Tuple {
    int stops, dest, cost;

    public Tuple(int s, int d, int c) {
        this.stops = s;
        this.dest = d;
        this.cost = c;
    }
}

public class CheapestFlightWithMostKStops {
    public int cheapestFlight(int K, int[][] edges, int src, int dest, int N) {
        List<List<Pair>> adj = new ArrayList<>();
        for(int i=0; i<N; i++) adj.add(new ArrayList<>());

        for(int i=0; i<edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int cost = edges[i][2];

            adj.get(u).add(new Pair(v, cost));
        }

        Queue<Tuple> que = new LinkedList<>();
        que.offer(new Tuple(0, src, 0));

        int[] dist = new int[N];
        Arrays.fill(dist, (int)(1e9));
        dist[src] = 0;

        while (!que.isEmpty()) {
            Tuple tuple = que.poll();

            int stops = tuple.stops;
            int node = tuple.dest;
            int cost = tuple.cost;

            if(stops > K) continue;    // The inclusion of the current node via this path violates the stop constraint, 
                                        // so we do not explore this path further. 
            
            // or else just visit the neighbours with dest and cost to reach that des => use Pair class
            for(Pair it: adj.get(node)) {
                int v = it.dest;
                int wt = it.cost;

                // dijkstra's famous condition
                // dist[node] + wt < dist[neighbour] => update dist[neighbour]
                if(cost + wt < dist[v]) {
                    dist[v] = cost + wt;

                    que.offer(new Tuple(stops + 1, v, cost + wt));
                }
            }
        }

        if(dist[dest] == (int)(1e9)) return -1;     // not possible to reach dest with atmost k 
        return dist[dest];

    }
}
