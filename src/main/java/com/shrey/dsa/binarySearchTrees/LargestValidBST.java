package com.shrey.dsa.binarySearchTrees;
public class LargestValidBST {
    class Triplet {
        int maxsize, maxNode, minNode;

        public Triplet(
            int maxSize,
            int maxNode,
            int minNode
        ) {
            this.maxsize = maxSize;
            this.maxNode = maxSize;
            this.minNode = minNode;
        }
    }

    public int largestBSTSubtree(Node root) {
        return largestBSTHelper(root).maxsize;
    }

    public Triplet largestBSTHelper(Node root) {
        if(root == null) {
            return new Triplet(0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        // left 
        var left = largestBSTHelper(root.left);
        // right 
        var right = largestBSTHelper(root.right);

        // validity check for root 
        if(left.maxNode < root.data && root.data < right.minNode) {     // check max from left and min from right for validity of BST
            // valid bst
            return new Triplet(
                left.maxsize + right.maxsize + 1, 
                Math.max(root.data, right.maxNode),     // return max value from right for further use in current BST
                Math.min(root.data, left.minNode)     // return min value from left for further use in current BST
            );
        }

        return new Triplet(
            Math.max(left.maxsize, right.maxsize), 
            Integer.MAX_VALUE,
            Integer.MIN_VALUE
        );
    }
}
