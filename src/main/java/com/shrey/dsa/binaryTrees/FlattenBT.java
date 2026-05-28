package com.shrey.dsa.binaryTrees;

import java.util.*;

public class FlattenBT {
    Node prev = null;
    public void flattenBTRecur(Node root) {
        if(root == null) return;
        // do for right first
        flattenBTRecur(root.right);
        flattenBTRecur(root.left);

        root.right = prev;

        prev = root;
    }

    public void flattenStk(Node root) {
        Stack<Node> stk = new Stack();
        stk.push(root);
        while(!stk.isEmpty()) {

            Node curr = stk.pop();

            if(curr.right != null) {
                stk.push(curr.right);
            }
    
            if(curr.left != null) {
                stk.push(curr.left);
            }
    
            if(!stk.isEmpty()) {
                Node child = stk.peek();

                curr.right = child;
            }
            curr.left = null;
        } 
    }

    public void flattenBTIter(Node root) {
        Stack<Node> stk = new Stack<>();
        stk.push(root);

        Node curr = root;

        while(curr != null) {
            Node node = stk.pop();

            if(node.left != null) {
                Node temp = node.left;

                while(temp.right != null) { temp = temp.right; }

                temp.right = curr.right;
                curr.right = curr.left;

                curr.left = null;
            }

            curr = curr.right;
        }
    }
}
