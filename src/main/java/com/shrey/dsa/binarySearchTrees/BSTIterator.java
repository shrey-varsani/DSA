package com.shrey.dsa.binarySearchTrees;

import java.util.*;

public class BSTIterator {
    Stack<Node> stk = new Stack<>();
    public BSTIterator(Node root) {
        pushAllLefts(root);
    }
    
    public int next() {
            // take the first element > current val of node
            Node curr = stk.pop();

            // add right part of curr node
            pushAllLefts(curr.right);
            // return that 
            return curr.data;

    }
    
    public boolean hasNext() {
        return !stk.isEmpty();
    }

    public void pushAllLefts(Node node) {
        for(; node != null; stk.push(node), node = node.left);
    }
}
