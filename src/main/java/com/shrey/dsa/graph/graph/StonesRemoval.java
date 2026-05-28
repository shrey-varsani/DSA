package com.shrey.dsa.graph.graph;

import java.util.*;

class StoneDSU {
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public StoneDSU(int n) {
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

    public void unionBySize(int u, int v) {
        int pu = findUParent(u);
        int pv = findUParent(v);

        if(pu == pv) return;

        if(size.get(pu) < size.get(pv)) {
            parent.set(pu, pv);
            size.set(pv, size.get(pu) + size.get(pv));
        } else {
            parent.set(pv, pu);
            size.set(pu, size.get(pu) + size.get(pv));
        }
    }
}
public class StonesRemoval {
    public int removeStones(int[][] stones) {
        // dfs 

        // given => coordinates 
        // rank stones based on their number of row
        // oth row => stone 0
        // 1st row => stone 1

        int totalStones = stones.length;
        boolean[] visited = new boolean[totalStones];

        int components = 0;

        for(int i=0; i<totalStones; i++) {
            if(!visited[i]) {
                dfs(i, stones, visited);
                // after 1 dfs => whole component is ready now 
                // next dfs => new component
                components++;       
            }
        }

        return totalStones - components;
    }

    public void dfs(int stoneIdx, int[][] stones, boolean[] visited) {
        visited[stoneIdx] = true;

        // iterate over all other stones for current stone at stoneIdx
        for(int i=0; i<stones.length; i++) {
            if(!visited[i]) {
                // avoid infinite recursion

                // check for the same column or same row
                if(stones[stoneIdx][0] == stones[i][0] ||   // shares same row
                    stones[stoneIdx][1] == stones[i][1]     // shares same column
                ) {
                    dfs(i, stones, visited);    // start dfs for the current stone
                }
            }
        }
    }

    public int StonesRemovalOpt(int[][] stones, int n) {
        // stones[i][j] => coordinates

        int totalStones = stones.length;

        int maxRow = 0, maxCol = 0;

        for(int i=0; i<n; i++) {
            maxRow = Math.max(maxRow, stones[i][0]);
            maxCol = Math.max(maxCol, stones[i][1]);
        }

        StoneDSU set = new StoneDSU(maxCol + maxRow + 1);
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++) {
            int nRow = stones[i][0];
            int nCol = stones[i][1] + maxRow + 1;

            map.put(nRow, 1);
            map.put(nCol, 1);

            set.unionBySize(nRow, nCol);
        }

        int cnt = 0;

        for(var it: map.entrySet()) {
            if(set.findUParent(it.getKey()) == it.getKey()) {
                cnt++;
            }
        }

        return totalStones - cnt;
    }

    public int StonesRemoval2nd(int[][] stones, int n) {
        int maxRow = 0, maxCol = 0;

        int totalStones = stones.length;

        for(int[] stone: stones) {
            maxRow = Math.max(maxRow, stone[0]);
            maxCol = Math.max(maxCol, stone[1]);
        }

        StoneDSU set = new StoneDSU(maxRow + maxCol + 1);
        int components = n;

        for(int[] s: stones) {
            int nRow = s[0], nCol = nRow + s[1] + 1;

            if(set.findUParent(nRow) != set.findUParent(nCol)) {
                set.unionBySize(nRow, nCol);
                components--;
            }
        }

        return totalStones - components;
    }
}
