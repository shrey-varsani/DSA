package com.shrey.dsa.graph.graph;

import java.util.Arrays;
import java.util.PriorityQueue;

class DijkstraPair implements Comparable<DijkstraPair>{
    int node, wt;

    public DijkstraPair(int node, int wt) {
        this.node = node;
        this.wt = wt;
    }

    @Override
    public int compareTo(DijkstraPair other) {
        return this.wt - other.wt;
    }
}
public class Dijkstra {
    // find shortest path
    public void shortestPath(WeightedGraph graph, int src) {
        boolean[] visited = new boolean[graph.V];

        // visited[src] = true;   don't do this while using bfs 
        int[] dist = new int[graph.V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<DijkstraPair> que = new PriorityQueue<>();
        que.offer(new DijkstraPair(src, 0));

        while(!que.isEmpty()) {
            // no recursion

            // just poll and do the work
            DijkstraPair currPair = que.poll();
            int currNode = currPair.node;
            int currDist = currPair.wt;

            if(currDist > dist[currNode]) continue;
            /*
            ✔ Example that shows why it's needed

            Assume we find a path to node 4:

            dist[4] = 10


            Later we find a shorter path:

            dist[4] = 6


            We add both to the priority queue:

            (4, 10)
            (4, 6)


            Priority queue will pop (4, 6) first.

            Now dist[4] = 6.

            Later, PQ pops (4, 10).

            Now our check prevents using it:

            if (10 > dist[4])  // dist[4] is 6
                continue;      // skip!


            Correct.
            
             */
            if(visited[currNode]) continue;

            visited[currNode] = true;

            for(DijkstraPair neighbour: graph.getAdj().get(currNode)) {
                int newDist = dist[currNode] + neighbour.wt;

                if(newDist < dist[neighbour.node]) {
                    dist[neighbour.node] = newDist;
                    que.offer(new DijkstraPair(neighbour.node, newDist));
                }
            }
        }
        
        for(int i=0; i<graph.V; i++) {
            System.out.println(src + " -> " + dist[i]);
        }
    }

    public static void main(String[] args) {
        WeightedGraph wg = new WeightedGraph(6);
        wg.addEdge(0,1,2);
        wg.addEdge(0,2,4);
        wg.addEdge(1,2,1);
        wg.addEdge(1,3,7);
        wg.addEdge(2,4,3);
        wg.addEdge(4,3,2);
        wg.addEdge(3,5,1);
        wg.addEdge(4,5,5);

        Dijkstra d = new Dijkstra();
        d.shortestPath(wg, 0);
    }
}
