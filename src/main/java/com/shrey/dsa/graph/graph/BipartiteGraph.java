package com.shrey.dsa.graph.graph;

import java.util.*;

public class BipartiteGraph {

    public boolean dfs(int[] nodes, int curr, Graph graph, int color) {
        nodes[curr] = color;

        for(int it: graph.getAdj().get(curr)) {
            if(nodes[it] == -1) {
                boolean hasInNextCall = dfs(nodes, curr, graph, color);     // neighbour with the same color in next call
                if(!hasInNextCall) return false;
            } else if(nodes[it] == color) {     // neighbour with the same color 
                return false;
            }
        }

        return true;
    }
    public boolean isBipartite(int[] nodes, Graph graph) {
        Arrays.fill(nodes, -1);

        for(int i=0; i<graph.V; i++) {
            if(nodes[i] == -1) {
                // do dfs
                boolean isNotBipartite = dfs(nodes, i, graph, 0);
                if(isNotBipartite) return false;
            }
        }

        return true;
    }


}
