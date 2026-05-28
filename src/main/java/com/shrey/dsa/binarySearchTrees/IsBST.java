package com.shrey.dsa.binarySearchTrees;

public class IsBST {
    public boolean isBST(Node root) {
        if(root == null) return true;

        long max = Long.MAX_VALUE;
        long min = Long.MIN_VALUE;
        return IsValidBST(root, min, max);
    }

    public boolean IsValidBST(Node root, long max, long min) {
        if(root == null) return true;

        if(root.data <= min || root.data >= max) return false;

        return IsValidBST(root.left, root.data, min) && IsValidBST(root.right, max, root.data);
    }

    public Node lca(Node root, int p, int q) {
        if(root == null) return null;

        int curr = root.data;
        if(curr < p && curr < q) {
            // go to right
            lca(root.right, p, q);
        } 
        if(curr > p && curr > q) {
            // go to left
            lca(root.left, p, q);
        }

        return root;
    }
}
