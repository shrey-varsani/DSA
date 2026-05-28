package com.shrey.dsa.graph.graph;

import java.util.*;

public class DisjointSet {      // DSU => Disjoint Set Union
    List<Integer> rank = new ArrayList<>();     
    List<Integer> parent = new ArrayList<>();   
    List<Integer> size = new ArrayList<>();     // no of nodes in current component

    public DisjointSet(int n) {
        for(int i=0; i<=n; i++) {
            rank.add(0);
            parent.add(i);
        }
    }

    public int findUParent(int node) {

        // recursion
        if(node == parent.get(node)) {
            return node;
        }

        // Path compression happens on the way back, 
        // not on the way down.

        int ulParent_of_node = findUParent(node);
        parent.set(node, ulParent_of_node);

        return parent.get(node);
    }

    public int findUParentIter(int node) {

        int root = node;
        while(root != parent.get(root)) {
            root = parent.get(root);
        }

        // path compression
        while(node != root) {
            int par = parent.get(node);
            parent.set(node, par);
            node = par;
        }

        return root;
    }

    public void unionByRank(int u, int v) {
        int up_u = findUParent(u);
        int up_v = findUParent(v);

        if(up_u == up_v) return;
        
        if(rank.get(up_v) > rank.get(up_u)) {
            parent.set(up_u, up_v);
        } else if(rank.get(up_u) > rank.get(up_v)) {
            parent.set(up_v, up_u);
        } else {
            // ranks are same

            // append anyone to other one 
            // update the rank by one 

            parent.set(up_v, up_u);
            // parent of v is u 
            // update the rank by 1 for u
            rank.set(up_u, rank.get(up_u) + 1);
        }
    }

    public void unionBySize(int u, int v) {
        // get size of parents of both

        int parent_u = findUParent(u);
        int parent_v = findUParent(v);

        // track of size of parents 
        int size_u = size.get(parent_u);
        int size_v = size.get(parent_v);

        if(parent_u == parent_v) return;

        if(size_u < size_v) {
            parent.set(parent_u, parent_v);
            size.set(parent_v, size.get(size_v) + size.get(size_u));
        } else {
            parent.set(parent_v, parent_u);
            size.set(parent_u, size.get(size_v) + size.get(size_u));
        }
    }

    public static void main(String[] args) {
        DisjointSet set = new DisjointSet(7);

        set.unionByRank(1, 2);
        set.unionByRank(2, 3);
        set.unionByRank(4, 5);
        set.unionByRank(6, 7);
        set.unionByRank(5, 6);
        set.unionByRank(3, 7);

        if(set.findUParent(3) == set.findUParent(7)) {
            System.out.println("Same");
        } else System.out.println("Not Same");

        set.unionByRank(3, 7);
        if(set.findUParent(3) == set.findUParent(7)) {
            System.out.println("Same");
        } else System.out.println("Not Same");
    }
}
