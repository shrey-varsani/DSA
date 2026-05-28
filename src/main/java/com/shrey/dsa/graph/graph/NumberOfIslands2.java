package com.shrey.dsa.graph.graph;

import java.util.*;
public class NumberOfIslands2 {
    public List<Integer> numOfIslands(
        int n, int m,
        int[][] operators
    ) {
        boolean[][] visited = new boolean[n][m];
        int cnt = 0;
        List<Integer> ans = new ArrayList<>();
        // ans has list of number of islands at each level in graph

        int len = operators.length;

        DSU set = new DSU(n * m);

        for(int i=0; i<len; i++) {
            // for every operator
            int rowIdx = operators[i][0];
            int colIdx = operators[i][1];

            if(visited[rowIdx][colIdx]) {
                ans.add(cnt);
                continue;
            }

            // otherwise
            visited[rowIdx][colIdx] = true;
            cnt++;      // increment for island

            // check in four direction for current island => (rowIdx, colIdx)
            int[] dRow = {-1, 0, 1, 0};
            int[] dCol = {0, -1, 0, 1};

            for(int idx=0; idx<4; idx++) {
                int nRow = dRow[idx] + rowIdx;
                int nCol = dCol[idx]+ colIdx;

                if(nRow >= 0 && nCol >= 0 && nRow < n && nCol < m) {
                    // isValid => visit
                    if(visited[nRow][nCol]) {
                        // it's island already
                        // find parents 
                        // find node numbers

                        int currNode_no = rowIdx * n + colIdx;
                        int nNode_no = nRow * n + nCol;

                        // check for parents
                        if(set.findUParent(currNode_no) != set.findUParent(nNode_no)) {
                            /*
                            The current cell and its neighbor are two different islands so far.”

                            You should merge them
                            If that’s true, then:
                            And since two islands become one → decrease island count
                             */
                            set.unionBySize(currNode_no, nNode_no);
                            cnt--;
                        }

                        // if both parents are same 
                        // nothing changes 
                        // part of same component
                    }
                }
            }

            // checked for current (rowIdx, colIdx)
            ans.add(cnt);
        }
        return ans;
    }
}
