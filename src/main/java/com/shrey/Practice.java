package com.shrey;

import com.shrey.dsa.binaryTrees.Node;

public class Practice {

    class Node {
        Node left, right;
        int data;

        public Node(int data) {
            this.data = data;
        }
    }

    public int diameter = 0;

    public int height(Node node) {
        if(node == null) return 0;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        diameter = Math.max(diameter, rightHeight + leftHeight);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public int diameter(Node node) {
        diameter = 0;
        height(node);
        return diameter;
    }

    public boolean checkForBalanced(Node root) {
        return heightforBalance(root) != -1;
    }

    public int heightforBalance(Node node) {
        int leftHeight = heightforBalance(node.left);
        if(leftHeight == -1) return -1;
        int rightHeight = heightforBalance(node.right);
        if(rightHeight == -1) return -1;

        int diff = Math.abs(rightHeight - leftHeight);

        if(diff >= 1) return -1;
        return Math.max(rightHeight, leftHeight) + 1;
    }
}


