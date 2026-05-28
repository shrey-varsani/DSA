package com.shrey.dsa.binarySearchTrees;

public class SwapNodes {
    Node first, prev, middle, last;

    public SwapNodes(Node prev, Node first, Node middle, Node last) {
        this.prev = prev;
        this.first = first;
        this.middle = middle;
        this.last = last;
    }

    public void recoverTree(Node root) {
        // do inorder
        first = middle = last = null;
        prev = new Node(Integer.MIN_VALUE);

        inorder(root);
        if(first != null && last != null) {
            int it = first.data;
            first.data = last.data;
            last.data = it;
        }
        // can't put else as that might be middle != null && last != null which is not even needed in this scenario => so just use else if 
        else if(first != null && middle != null) {
            int it = first.data;
            first.data = middle.data;
            middle.data = it;
        }

        // violation of BST rule => store prev, middle and last
    } 

    public void inorder(Node root) {
        if(root == null) return;
        inorder(root.left);

        if(prev != null && prev.data > root.data) {
            if(first == null) {
                // store root as last 
                // store first bigger value(prev) as middle
                first = prev;
                middle = root;
            } else {
                last = root;
            }
        }

        prev = root;
        inorder(root.right);
    }
}
