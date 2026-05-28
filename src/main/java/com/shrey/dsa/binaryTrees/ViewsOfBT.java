package com.shrey.dsa.binaryTrees;

import java.util.*;

public class ViewsOfBT {
    class Pair {
        Node node;
        int dist;

        public Pair(Node node, int dist) {
            this.node = node;
            this.dist = dist;
        }
    }
    public List<Integer> topView(Node root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        TreeMap<Integer, Integer> map = new TreeMap<>();

        Queue<Pair> que = new LinkedList<>();
        que.offer(new Pair(root, 1));

        while (!que.isEmpty()) {
            Pair pair = que.poll();

            Node node = pair.node;
            int dist = pair.dist;

            map.putIfAbsent(dist, node.data);

            if(node.left != null) que.offer(new Pair(node.left, dist - 1));
            if(node.right != null) que.offer(new Pair(node.right, dist + 1));
        }

        for(Integer val: map.values()) {
            res.add(val);
        }

        return res;
    }

    public List<Integer> bottomView(Node root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> que = new LinkedList<>();
        que.offer(new Pair(root, 0));

        while (!que.isEmpty()) {
            Pair pair = que.poll();

            Node node = pair.node;
            int dist = pair.dist;

            // if(!map.containsKey(dist)) {
            //     map.put(dist, node.data);
            // } else {
            //     // override it
            //     map.put(dist, node.data);
            // }

            map.put(dist, node.data);

            if(node.left != null) {
                que.offer(new Pair(node.left, dist - 1));
            }

            if(node.right != null) {
                que.offer(new Pair(node.right, dist + 1));
            }
        }

        for(int val: map.values()) {
            res.add(val);
        }

        return res;
    }

    public List<Integer> leftView(Node root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while (!que.isEmpty()) {
            int size = que.size();

            for(int i=0; i<size; i++) {
                Node node = que.poll();
                if(i == 0) res.add(node.data);      // pick the first node of the current level

                if(node.left != null) que.offer(node.left);
                if(node.right != null) que.offer(node.right);
            }
        }

        for(int val: map.values()) {
            res.add(val);
        }

        return res;
    }

    public List<Integer> rightView(Node root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while (!que.isEmpty()) {
            int size = que.size();

            for(int i=0; i<size; i++) {
                Node node = que.poll();
                if(i == size - 1) res.add(node.data);      // pick the last node of the current level

                if(node.left != null) que.offer(node.left);
                if(node.right != null) que.offer(node.right);
            }
        }

        return res;
    }

    public boolean isSymmetric(Node root) {
        if(root == null) return true;

        return isMirror(root.left, root.right);
    }

    public boolean isMirror(Node root1, Node root2) {
        if(root1 == null || root2 == null) {
            return root1 == root2;
        }
        return root1.data == root2.data && isMirror(root1.left, root2.right) && isMirror(root1.right, root2.left);
    }
}
