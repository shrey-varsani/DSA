package com.shrey.dsa.binaryTrees;

import java.util.*;

public class DifferentTraversals {

    class Tuple {
        Node node;
        int col, row;

        public Tuple(Node node, int col, int row) {
            this.node = node;
            this.col = col;
            this.row = row;
        }
    }
    static boolean areIdentical(Node r1, Node r2) {
        // two diff roots => two diff trees

        if(r1 == null && r2 == null) return true;

        if(r1 == null || r2 == null) return false;

        return (r1.data == r2.data && (
            areIdentical(r1.left, r2.left)
        ) && (areIdentical(r1.right, r2.right)));
    }

    static List<List<Integer>> zigzagLevelOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        boolean fromLeft = false;

        while(!que.isEmpty()) {
            int currLevNodes = que.size();

            // list for upcoming level
            // put all nodes of current level in que
            List<Integer> temp = new ArrayList<>();

            for(int i=0; i<currLevNodes; i++) {
                
                Node curr = que.poll();
                temp.add(curr.data);

                if(curr.left != null) que.offer(curr.left);
                if(curr.right != null) que.offer(curr.right);
            }

            // check flag
            if(!fromLeft) {
                Collections.reverse(temp);
            }

            // put current level in result
            res.add(temp);

            // update the flag
            fromLeft = !fromLeft;
        }
        return res;
    }

    static List<List<Integer>> zigzagLevelOrder2(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        boolean fromLeft = false;

        while(!que.isEmpty()) {
            int currLevNodes = que.size();

            // list for upcoming level
            // put all nodes of current level in que
            List<Integer> temp = new ArrayList<>(Collections.nCopies(currLevNodes, 0));     // create an empty list 
            // for no of nodes at current level => initialize with 0

            /*
            Reason for nCopies => Might throw IndexOfOutBoundException
                            as we haven't initailzed it 
                            like we did in graph
             */

            for(int i=0; i<currLevNodes; i++) { 
                Node curr = que.poll();

                int idx = (fromLeft) ? i : (currLevNodes - i - 1);
                temp.set(idx, curr.data);

                // put children in queue
                if(curr.left != null) que.offer(curr.left);
                if(curr.right != null) que.offer(curr.right);
            }

            // put current level in result
            res.add(temp);

            // update the flag
            fromLeft = !fromLeft;
        }
        return res;
    }

    public static void addLeftBoundry(Node node, List<Integer> res) {
        Node curr = node.left;
        while(curr != null) {
            // should not be leaf node
            if(!isLeaf(curr)) res.add(curr.data);

            // go to left or right
            if(curr.left != null) curr = curr.left;
            else curr = curr.right;
        } 
    }

    public static void addLeaves(Node node, List<Integer> res) {
        if(node == null) return;
        // inorder traversal
        if(isLeaf(node)) {
            res.add(node.data);
            return;
        }

        addLeaves(node.left, res);
        addLeaves(node.right, res);
    }

    public static void addRightBoundry(Node node, List<Integer> res) {
        // use stack => to take node from bottom of tree

        Stack<Node> stk = new Stack<>();
        Node curr = node.right;

        while(curr != null) {
            if(!isLeaf(curr)) {
                stk.push(curr);
            }
    
            // go to right first then left
            if(curr.right != null) curr = curr.right;
            else curr = curr.left;
        }
        
        while(!stk.isEmpty()) {
            Node poped = stk.pop();
            res.add(poped.data);
        }
    }

    public List<Integer>printBoundry(Node root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;

        res.add(root.data);

        // print left
        addLeftBoundry(root, res);
        addLeaves(root, res);
        addRightBoundry(root, res);
        return res;

    }

    public static boolean isLeaf(Node node) {
        return (node.left == null && node.right == null);
    }

    public List<List<Integer>> verticalTraversal(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        // col 
        // row => sort in same column
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();

        Queue<Tuple> que = new LinkedList<>();
        que.offer(new Tuple(root, 0, 0));

        while (!que.isEmpty()) {
            Tuple tuple = que.poll();
            Node node = tuple.node;
            int col = tuple.col;
            int row = tuple.row;

            // traversal 
            map.putIfAbsent(col, new TreeMap<>());
            // for current column col => new TreeMap
            map.get(col).putIfAbsent(row, new PriorityQueue<>());
            // put values of row in PriorityQueue
            map.get(col).get(row).add(node.data);

            // go for children
            if(node.left != null) que.offer(new Tuple(node.left, col - 1, row + 1));
            if(node.right != null) que.offer(new Tuple(node.right, col - 1, row + 1));
        }

        // retrieve
        // first col by col
        for(TreeMap<Integer, PriorityQueue<Integer>> cols: map.values()) {
            List<Integer> colNodes = new ArrayList<>();
            // row by row
            for(PriorityQueue<Integer> rowNodes: cols.values()) {       // pq contains Integer not Node itself
                // every rowNode is in pq
                while(!rowNodes.isEmpty()) {
                    colNodes.add(rowNodes.poll());
                }
            }

            res.add(colNodes);
        }

        return res;
    }
}
