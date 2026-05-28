package com.shrey.dsa.binarySearchTrees;

import java.util.*;

public class InorderSuccessorPredecessor {
    public Node successor(Node root, int target) {
        if(root == null) return null;

        Node curr = root;
        Node res = null;
        while(curr != null) {
            if(curr.data > target) {
                res = curr;
                curr = curr.left;
            } else curr = curr.right;
        }

        return res;
    }

    public Node predecessor(Node root, int target) {
        if(root == null) return null;

        Node curr = root;
        Node res = null;

        while(curr != null) {
            if(curr.data < target) {
                res = curr;
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        return res;
    }

    public List<Node> rSuccessorPredecessor(Node root, int target) {
        List<Node> res = new ArrayList<>();
        if(root == null) return res;
        Node pred = null, succ = null;

        // pred < target < succ

        Node curr = root;
        while(curr != null) {
            if(curr.data < target) {
                pred = curr;
                curr = curr.right;
            } else if(curr.data > target) {
                succ = curr;
                curr = curr.left;
            } else {
                // if curr root is the target
                // pred will be in leftSubtree and succ will be in rightSubtree
                
                // pred => right most in left subtree
                if(curr.left != null) {
                    Node temp = curr.left;
                    while(temp.right != null) {
                        temp = temp.right;
                    }
                    pred = temp;
                } 
                
                if(curr.right != null){
                    Node temp = curr.right;
                    while(temp.left != null) {
                        temp = temp.left;
                    }
                    succ = temp;
                }

                break;
            }
        }

        res.add(pred);
        res.add(succ);
        

        return res;
    }
}
