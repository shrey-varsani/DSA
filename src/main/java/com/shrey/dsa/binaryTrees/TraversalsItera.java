package com.shrey.dsa.binaryTrees;

import java.util.*;

public class TraversalsItera {
    public List<Integer> preOrder(Node root, List<Integer> res) {

        // for root => root, left, right

        Stack<Node> stk = new Stack<>();

        while(!stk.isEmpty()) {
            Node curr = stk.pop();
            res.add(curr.data);

            if(curr.right != null) stk.push(curr.right);
            if(curr.left != null) stk.push(curr.left);
        }
        return res;
    }

    public List<Integer> inOrder(Node root, List<Integer> res) {
        Stack<Node> stk = new Stack<>();
        Node temp = root;

        // root => left, root, right
        while(!stk.isEmpty()) {
            while(temp != null) { stk.push(temp); temp = temp.left; }

            temp = stk.pop();
           res.add(temp.data);
           // go to the right
           temp = temp.right;

        }
            // print temp's parent => root node
           

           return res;
    }

    public List<Integer> postOrder(Node root, List<Integer> res) {
        if(root == null) return new ArrayList<>();
        Stack<Node> s1 = new Stack<>();
        Stack<Node> s2 = new Stack<>();
        Node curr = root;

        // we will collect from s2

        s1.push(root);
        while(!s1.isEmpty()) {
            curr = s1.pop();

            s2.push(curr);
            // put left, right  => s1 stack => right, left(in pop)
            // s2 will give left then right
            if(curr.left != null) s1.push(curr.left);
            if(curr.right != null) s1.push(curr.right);
        }

        while(!s2.isEmpty()) {
            res.add(s2.pop().data);
        }

        return res;
    }

    public List<Integer> postOrder1Stack(Node root, List<Integer> res) {
        List<Integer> ans = new ArrayList<>();
        // root => left, right, root
        Node curr = root;
        Stack<Node> stk = new Stack<>();
        while(curr != null || !stk.isEmpty()) {
            if(curr != null) {
                stk.push(curr);
                curr = curr.left;
            } else {
                Node temp = stk.peek().right;
                if(temp == null) {
                    temp = stk.pop();
                    res.add(temp.data);

                    while(!stk.isEmpty() && stk.peek().right == temp) {
                        temp = stk.pop();
                        res.add(temp.data);
                    }
                } else {
                    curr = temp;
                }
            }
        }
        return res;
    }

    public void preInPost(
        Node root,
        List<Integer> pre,
        List<Integer> in,
        List<Integer> post
    ) {
        if(root == null) return;

        Stack<Pair> stk = new Stack<>();
        stk.push(new Pair(root, 1));

        while (!stk.isEmpty()) {
            Pair curr = stk.pop();

            if(curr.state == 1) {
                pre.add(curr.node.data);
                curr.state++;
                stk.push(curr);

                if(curr.node.left != null) {
                    stk.push(new Pair(curr.node.left, 1));
                }
            } else if(curr.state == 2) {
                in.add(curr.node.data);
                curr.state++;
                stk.push(curr);

                if(curr.node.right != null) {
                    stk.push(new Pair(curr.node.right, 1));
                }
            } else {
                // no more increment for state (max is allowed to 3)
                post.add(curr.node.data);
            }
        }

        return;
    }
}

class Pair {
    Node node;
    int state;

    public Pair(Node node, int state) {
        this.node = node;
        this.state = state;
    }
}

