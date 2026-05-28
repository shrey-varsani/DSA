package com.shrey.dsa.binarySearchTrees;

import java.util.*;

public class KthSmallestLargest {
    int counter = 0;
    Node res = null;
    public int kthSmallest(Node root, int k) {
        // inorder => already sorted => pick third 
        // use counter to reduce no of nodes in the traversal 
        // to reduce TC

        List<Integer> res = new ArrayList<>();
        inorder(res, root);
        return res.get(k - 1);      // element at (k-1)th idx
   }

    public void inorder(List<Integer> res, Node root) {
        if(root == null) return;

        inorder(res, root.left);
        res.add(root.data);
        inorder(res, root.right);
    }

    public int kthSmallestCounterApp(Node root, int k) {
        helperInorder(root, k);
        return res.data;
    }

    public void helperInorder(Node root, int k) {
        if(root == null) return;

        helperInorder(root.left, k);
        counter++;
        if(counter == k) {
            res = root;
            return;
        }

        helperInorder(root.right, k);
    }
}
