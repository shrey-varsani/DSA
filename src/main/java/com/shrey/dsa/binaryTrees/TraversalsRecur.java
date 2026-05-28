package com.shrey.dsa.binaryTrees;

import java.util.*;

public class TraversalsRecur {
    public void preOrder(Node root, List<Integer> res) {
        // root, left, right
        if(root == null) return;

        res.add(root.data);
        preOrder(root.left, res);
        preOrder(root.right, res);
    }

    public void postOrder(Node root, List<Integer> res) {
        if(root == null) return;

        postOrder(root.left, res);
        postOrder(root.right, res);
        res.add(root.data);
    }

    public void inOrder(Node root, List<Integer> res) {
        if(root == null) return;

        inOrder(root.left, res);
        res.add(root.data);
        inOrder(root.right, res);
    }

    public void levelOrder(Node root, List<Integer> res) {
        // put node
        // take out of que
        // put it's children

        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while(!que.isEmpty()) {
            Node curr = que.poll();

            res.add(curr.data);

            if(curr.left != null) {
                que.offer(curr.left);
            }
            if(curr.right != null) {
                que.offer(curr.right);
            }
        }
    }

    public void levelOrderLevelSize(Node root, List<List<Integer>> res) {
        Queue<Node> que = new LinkedList<>();

        que.offer(root);

        while(!que.isEmpty()) {
            // curr level size
            int currLev = que.size();
            
            List<Integer> temp = new ArrayList<>();
            for(int i=0; i<currLev; i++) {
                Node levelNode = que.poll();
                temp.add(levelNode.data);

                // put children of levelNode
                if(levelNode.left != null) que.offer(levelNode.left);
                if(levelNode.right != null) 
                    que.offer(levelNode.right);
            }

            res.add(temp);
        }
    }
}
