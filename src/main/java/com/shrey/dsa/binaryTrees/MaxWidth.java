package com.shrey.dsa.binaryTrees;

import java.util.*;

public class MaxWidth {
    class Pair {
        Node node;
        int idx;

        public Pair(Node node, int idx) {
            this.node = node;
            this.idx = idx;
        }
    }
    public int maxWidth(Node root) {
        if(root == null) return 0;

        int res = -1;

        Queue<Pair> que = new LinkedList();
        que.offer(new Pair(root, 0));

        while(!que.isEmpty()) {
            int size = que.size();
            int startIdx = 0, endIdx = 0;
            int minPossIdx = que.poll().idx;

            for(int i=0; i<size; i++) {
                Pair pair = que.poll();
                Node node = pair.node;
                int currIdx = pair.idx - minPossIdx;

                if(i == 0) startIdx = currIdx;          // first node at current level
                if(i == size - 1) endIdx = currIdx;     // last node at current level

                if(node.left != null) que.offer(new Pair(node.left, currIdx * 2 + 1));
                if(node.right != null) que.offer(new Pair(node.right, currIdx * 2 + 2));
            }

            // for curr level
            res = Math.max(res, endIdx - startIdx + 1);
        }

        return res;
    }
}
