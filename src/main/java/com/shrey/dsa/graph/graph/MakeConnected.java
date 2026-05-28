package com.shrey.dsa.graph.graph;

import java.util.*;

class DSUMakeConnected {
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public DSUMakeConnected(int n) {
        for(int i=0; i<n; i++) {
            parent.add(i);
            size.add(1);
        }
    }

    public int findUParent(int node) {
        if(parent.get(node) == node) return node;

        int par = findUParent(parent.get(node));
        parent.set(node, par);

        return parent.get(node);
    }

    public void uninonBySize(int u, int v) {
        int pu = findUParent(u);
        int pv = findUParent(v);

        if(pu == pv) return;

        if(size.get(pv) < size.get(pu)) {
            parent.set(pv, pu);
            size.set(pu, size.get(pu) + size.get(pv));
        } else {
            parent.set(pu, pv);
            size.set(pv, size.get(pu) + size.get(pv));
        }
    }
}
public class MakeConnected {
    public int makeConnected(int n, int[][] connections) {

        DSUMakeConnected set = new DSUMakeConnected(n);

        int extraEdges = 0;
        int cnt = 0;

        for(int[] edge: connections) {
            int u = edge[0], v = edge[1];

            // DSU for u and v
            if(set.findUParent(u) == set.findUParent(v)) extraEdges++;
            else {
                set.uninonBySize(u, v);
            }
        }

        for(int i=0; i<n; i++) {
            if(set.findUParent(i) == i) cnt++;
        }

        int idealAns = cnt - 1;
        return (extraEdges >= idealAns) ? idealAns : -1;
    }
}
