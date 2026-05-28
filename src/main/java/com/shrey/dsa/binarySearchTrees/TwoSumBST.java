package com.shrey.dsa.binarySearchTrees;

import java.util.*;

public class TwoSumBST {
    Set<Integer> set = new HashSet<>();
    public boolean findTarget(Node root, int k) {
        if(root == null) return false;

        if(set.contains(k - root.data)) return true;

        set.add(root.data);

        // go for further search in BST
        return findTarget(root.left, k) || findTarget(root.right, k);
    }
}
