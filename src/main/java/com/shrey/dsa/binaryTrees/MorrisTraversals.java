package com.shrey.dsa.binaryTrees;

import java.util.*;

public class MorrisTraversals {
    public List<Integer> inorder(Node root) {
        List<Integer> res = new ArrayList<>();

        Node curr = root;
        while(curr != null) {
            if(curr.left != null) {
                // pointer to store the curr root for the binary tree 
                // create a thread pointer from right most node from left subtree to curr root 
                Node thread = curr.left;
                while(thread.right != null && thread.right != curr) {
                    thread = thread.right;
                }

                if(thread.right == null) {
                    // connect thread pointer from last to curr root
                    thread.right = curr;
                    // now move curr to left 
                    curr = curr.left;
                } else {
                    // thread is pointing to curr root
                    // cut the thread pointer 
                    thread.right = null;
                    // move to right now (based on inorder after root)
                    res.add(curr.data);
                    curr = curr.right;
                }
            } else {
                // no left pointer anymore 
                // print root and move to right
                res.add(curr.data);
                curr = curr.right;
            }
        }

        return res;
    }

    public List<Integer> preorder(Node root) {
        List<Integer> res = new ArrayList<>();

        Node curr = root;
        while(curr != null) {
            if(curr.left != null) {
                Node thread = curr.left;

                while(thread.right != null && thread.right != curr) {
                    thread = thread.right;
                }

                if(thread.right == null) {
                    thread.right = curr;
                    res.add(curr.data); // before moving to left for curr root
                    curr = curr.left;
                } else {            // thread is pointing to curr root
                    thread.right = null;
                    curr = curr.right;
                }
            } else {
                res.add(curr.data);
                curr = curr.right;
            }
        }

        return res;
    }

    // public List<Integer> postorder(Node root) {
        
    // }
}
