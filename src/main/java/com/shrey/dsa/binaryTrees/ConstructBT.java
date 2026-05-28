package com.shrey.dsa.binaryTrees;

import java.util.*;

public class ConstructBT {
    public Node buildTree(
        int[] inOrder, 
        //int[] postOrder,
        int[] preOrder
    ) {
        // if(inOrder == null || postOrder == null || inOrder.length != postOrder.length) return null;

        if(inOrder == null || preOrder == null || inOrder.length != preOrder.length) return null;

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<inOrder.length; i++) {
            map.put(inOrder[i], i);
        }

        return buildTreeInOrderPost(inOrder, 0, inOrder.length - 1, preOrder, 0, preOrder.length - 1, map);

        // return buildTreeInOrderPost(inOrder, 0, inOrder.length - 1, postOrder, 0, postOrder.length - 1, map);
    }

    public Node buildTreePreIn(int[] preOrder, int preSt, int preEnd, int[] inOrder, int inSt, int inEnd, Map<Integer, Integer> map) {
        if(preEnd < preSt || inEnd < inSt) return null;

        // get the root node from preOrder
        Node root = new Node(preOrder[preSt]);
        int rootIdx = map.get(preOrder[preSt]);

        int leftNodes = rootIdx - preSt;

        // build left and right subtrees from the current root node
        root.left = buildTreePreIn(preOrder, preSt + 1, preSt + leftNodes, inOrder, inSt, rootIdx - 1, map);

        root.right = buildTreePreIn(preOrder, preSt + leftNodes + 1, preEnd, inOrder, rootIdx + 1, inEnd, map);

        return root;
    }

    public Node buildTreeInOrderPost(int[] inOrder, int inSt, int inEnd, 
        int[] postOrder, int postSt, int postEnd,
        Map<Integer, Integer> map
    ) {
        if(inSt > inEnd || postSt > postEnd) return null;   // not possible anymore to build the tree
        // get root from postend 
        Node root = new Node(postOrder[postEnd]);
        int rootIdx = map.get(postOrder[postEnd]);
        // get left nodes from inorder
        int leftNodes = rootIdx - inSt;

        // build Tree for left subtree nodes
        root.left = buildTreeInOrderPost(inOrder, inSt, rootIdx - 1, postOrder, postSt, postSt + leftNodes - 1, map);      

        root.right = buildTreeInOrderPost(inOrder, rootIdx + 1, inEnd, postOrder, postSt + leftNodes, postEnd - 1, map);
        // exclude the current root from end of postOrder

        return root;
    }
}
