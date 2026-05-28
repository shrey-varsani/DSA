package com.shrey.dsa.graph.graph;

import java.util.HashSet;

public class MakeIslandLarger {
    public int largestIsland(int[][] grid) {

        int len = grid.length;

        DSU set = new DSU(len * len);

        HashSet<Integer> hash = new HashSet<>();
        int max = Integer.MIN_VALUE;
        
        // make components of 1
        for(int i=0; i<len; i++) {
            for(int j=0; j<len; j++) {
                if(grid[i][j] == 0) continue;

                int[] dRow = {-1, 0, 1, 0};
                int[] dCol = {0, -1, 0, 1};

                for(int idx=0; idx<4; idx++) {
                    int nRow = dRow[idx] + i;
                    int nCol = dCol[idx] + j;

                    if(nRow < len && nCol < len && nCol >= 0 && nRow >= 0
                        && grid[nRow][nCol] == 1
                    ) {
                        int node = (i * len) + j;
                        int adjNode = (nRow * len) + nCol;
                        set.unionBySize(node, adjNode);
                    }
                }
            }
        }

        // see components after searching of 0's to convert into 1
        for(int i=0; i<len; i++) {
            for(int j=0; j<len; j++) {
                if(grid[i][j] == 1) continue;

                int[] dRow = {-1, 0, 1, 0};
                int[] dCol = {0, -1, 0, 1};

                for(int idx=0; idx<4; idx++) {
                    int nRow = dRow[idx] + i;
                    int nCol = dCol[idx] + j;

                    if(nRow < len && nCol < len && nCol >= 0 && nRow >= 0
                        && grid[nRow][nCol] == 1
                    ) {
                        hash.add(set.findUParent((nRow * len) + nCol));
                    }
                }

                // after 4-directions check
                // add size of all collected compo. in hashset
                int totalSize = 0;
                for(var component: hash) {
                    totalSize += set.size.get(component);
                }

                max = Math.max(max, totalSize);
            }
        }

        // if grid consists of all 1's
        for(int i=0; i<len*len; i++) {
            // i => every cell no.
            // size of every compo.
            max = Math.max(max, set.size.get(set.findUParent(i)));
        }

        return max;
    } 
}
