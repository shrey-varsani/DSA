package com.shrey.dsa.binaryTrees;

public class TotalNodes {
    public int totalNodes(Node root) {
        // left sub tree nodes == right sub tree nodes => 2 ^ height - 1
        // else go for the left root

        int left = countLeftSubtreeHeight(root);
        int right = countRightSubtreeHeight(root);

        if(left == right) return ((2<<(left)) - 1);

        return countLeftSubtreeHeight(root.left) + countRightSubtreeHeight(root.right) + 1;
    }

    public int countLeftSubtreeHeight(Node root) {
        int cnt = 0;
        while(root.left != null) {
            cnt++;
            root = root.left;
        }

        return cnt;

        /*
        TC => O((LogN) ^ 2) => LogN => to computer height, second LogN => traversal in the worst case 
        SC => O(LogN)
         */
    }

    public int countRightSubtreeHeight(Node root) {
        int cnt = 0;
        while(root.right != null) {
            cnt++;
            root = root.right;
        }
        return cnt;
    }
}
