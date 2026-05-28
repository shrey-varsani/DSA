package com.shrey.dsa.binarySearchTrees;

public class InsertionDeletion {
    public Node insertNode(Node root, int val) {
        if(root == null) return new Node(val);
        
        Node curr = root;
        while(curr != null) {
            if(curr.data <= val) {
                // go to right only
                if(curr.right != null) {
                    curr = curr.right;
                } else {
                    // must be null
                    Node add = new Node(val);
                    curr.right = add;
                    break;
                }
            } else {
                if(curr.left != null) {
                    curr = curr.left;
                } else {
                    // must be null
                    Node add = new Node(val);
                    curr.left = add;
                    break;
                }
            }
        }

        return root;
    }

    public Node deleteNode(Node root, int target) {
        // either root or somewhere in the tree
        if(root == null) return null;

        if(root.data == target) {
            return helper(root);
        }

        Node temp = root.left;
        while (temp != null) {
            if(root.data > target) {
                // go to left to find target node first
                if(root.left != null && root.left.data == target) {
                    // pass root.left for helper function
                    root.left = helper(root.left);
                    break;
                } else {
                    root = root.left;
                }
            } else {
                // go to right side to find target node first
                if(root.right != null && root.right.data != target) {
                    root.right = helper(root.right);
                    break;
                } else {
                    root = root.right;
                }
            }
        }

        return temp;
    }

    public Node helper(Node root) {
        if(root.left == null) return root.right;
        else if(root.right == null) return root.left;

        Node rootRight = root.right;
        Node rightMostChild = getRightMost(root.left);
        rightMostChild.right = rootRight;

        return root.left;
    }

    public Node getRightMost(Node root) {
        if(root.right == null) return root;

        return getRightMost(root.right);
    }
}
