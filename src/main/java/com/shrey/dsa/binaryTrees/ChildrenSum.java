package com.shrey.dsa.binaryTrees;

import java.util.*;

public class ChildrenSum {
    public void childrenSum(Node root) {
        if(root == null) return;

        int child = 0;
        if(root.left != null) {
            child += root.left.data;
        }
        
        if(root.right != null) {
            child += root.right.data;
        }

        if(child >= root.data) {
            root.data = child;
        } else {
            if(root.left != null) root.left.data = root.data;
            else if(root.right != null) root.right.data = root.data;
        }

        childrenSum(root.left);
        childrenSum(root.right);

        int total = 0;
        if(root.left != null) total += root.left.data;
        if(root.right != null) total += root.right.data;
        if(root.left != null || root.right != null) total += root.data;
    }

    public void childrenSumByMax(Node root) {
        if(root == null) return;

        childrenSumByMax(root.left);
        childrenSum(root.right);

        // update children values 
        int left = (root.left != null) ? root.left.data : 0;
        int right = (root.right != null) ? root.right.data : 0;

        int maxVal = Math.max(root.data, left + right);

        root.data = maxVal;

        if(root.left != null) root.left.data = maxVal;
        if(root.right != null) root.right.data = maxVal;
    }

    public List<Integer> distanceK(Node root, Node target, int k) {
        List<Integer> res = new ArrayList<>();
        // mark parents
        Map<Node, Node> parentsMap = new HashMap<>();
        markParents(root, parentsMap, target); 
        Map<Node, Boolean> map = new HashMap<>();
        Queue<Node> que = new LinkedList<>();
        que.offer(root);
        map.put(root, true);
        int curr_lev = 0;

        while (!que.isEmpty()) {
            int size = que.size();
            if(curr_lev++ == k) break;

            for(int i=0; i<size; i++) {
                Node curr = que.poll();

                if(curr.left != null && !map.containsKey(curr.left)) {
                    que.offer(curr.left);
                    map.put(curr.left, true);
                }

                if(curr.right != null && !map.containsKey(curr.right)) {
                    que.offer(curr.right);
                    map.put(curr.right, true);
                }

                if(parentsMap.get(curr) != null && !map.containsKey(curr)) {
                    que.offer(parentsMap.get(curr));
                    map.put(parentsMap.get(curr), true);
                }
            }
        }

        while(!que.isEmpty()) {
            Node curr = que.poll();
            res.add(curr.data);
        }

        return res;
    }

    public void markParents(Node root, Map<Node, Node> map, Node target) {
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while (!que.isEmpty()) {
            Node curr = que.poll();

            if(curr.left != null) {
                // mark before offering to que
                map.put(curr.left, curr);
                que.offer(curr.left);
            }

            if(curr.right != null) {
                map.put(curr.right, curr);
                que.offer(curr.right);
            }
        }
    }

    public int burnTree(Node root, Node target) {
        Map<Node, Node> parent = new HashMap<>();
        markParents(root, parent, target);
        Map<Node, Boolean> visited = new HashMap<>();

        int burn = 0;

        Queue<Node> que = new LinkedList();
        que.offer(target);
        while(!que.isEmpty()) {

            int size = que.size();
            boolean isBurned = false;

            for(int i=0; i<size; i++) {
                Node curr = que.poll();
                burn++;
    
                // check for left, right and parent along side visited or not 
                if(curr.left != null && !visited.containsKey(curr.left)) {
                    que.offer(curr.left);
                    isBurned = true;
                }
    
                if(curr.right != null && !visited.containsKey(curr.right)) {
                    que.offer(curr.right);
                    isBurned = true;
                }
    
                if(parent.get(curr) != null && !visited.containsKey(parent.get(curr))) {
                    que.offer(parent.get(curr));
                    isBurned = true;
                }
            }

            if(isBurned) burn++;
        }

        return burn;
    }
}
