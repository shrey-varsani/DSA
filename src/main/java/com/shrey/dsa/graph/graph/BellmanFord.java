package com.shrey.dsa.graph.graph;

import java.util.*;
public class BellmanFord {
    public int[] bellman_ford(int V,
        ArrayList<ArrayList<Integer>> edges, int S
    ) {  
        int[] dist = new int[V];
        Arrays.fill(dist, (int)(1e9));
        dist[S] = 0;

        for(int i=0; i<V-1; i++) {
            for(List<Integer> it: edges) {
                int u = it.get(0);
                int v = it.get(1);
                int wt = it.get(2);

                if(dist[u] != (int)(1e9) && dist[u] + wt < dist[v]) {
                    dist[v] = wt + dist[u];
                }
            }
        }
        // Nth iteration check => Neg cycle
        for(List<Integer> it: edges) {
            int u = it.get(0);
            int v = it.get(1);  
            int wt = it.get(2);

            if(dist[u] != (int)(1e9) && dist[u] + wt < dist[v]) {
                int[] temp = new int[1];
                temp[0] = -1;
                return temp;
            }
        }

        return dist;
    }    
}
