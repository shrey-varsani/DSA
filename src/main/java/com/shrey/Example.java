package com.shrey;

import com.shrey.dsa.binaryTrees.*;
import java.util.*;

public class Example {

    class Node {
        Node left, right;
        int data;

        public Node(int data) {
            this.data = data;
        }
    }

    public void inorder(Node root, List<Integer> res) {
        if (root == null)
            return;

        inorder(root.left, res);
        res.add(root.data);
        inorder(root.right, res);
    }

    public void preorder(Node root, List<Integer> res) {
        if (root == null)
            return;

        res.add(root.data);
        preorder(root.left, res);
        preorder(root.right, res);
    }

    public void postorder(Node root, List<Integer> res) {
        if (root == null)
            return;

        postorder(root.left, res);
        postorder(root.right, res);
        res.add(root.data);
    }

    public List<Integer> levelOrderTraversal(Node root, List<Integer> res) {
        if (root == null)
            return res;
        Queue<Node> que = new LinkedList<>();
        que.offer(root);
        while (!que.isEmpty()) {
            int size = que.size();

            for (int i = 0; i < size; i++) {
                Node curr = que.poll();
                res.add(curr.data);

                if (curr.left != null)
                    que.offer(curr.left);
                if (curr.right != null)
                    que.offer(curr.right);
            }
        }

        return res;
    }

    public List<Integer> preorderIter(Node root, List<Integer> preorder) {
        if (root == null)
            return preorder;

        Stack<Node> stk = new Stack<>();
        stk.push(root);
        while (!stk.isEmpty()) {
            int size = stk.size();

            for (int i = 0; i < size; i++) {
                Node curr = stk.pop();

                preorder.add(curr.data);

                if (curr.right != null) {
                    stk.push(curr.right);
                }

                if (curr.left != null) {
                    stk.push(curr.left);
                }

            }

        }

        return preorder;
    }

    public List<Integer> inorderIter(Node root, List<Integer> inorder) {
        Stack<Node> stk = new Stack<>();
        Node temp = root;
        while (!stk.isEmpty() || temp  != null) {
            while (temp != null) {
                stk.push(temp);
                temp = temp.left;
            }

            temp = stk.pop();
            inorder.add(temp.data);
            if (temp.right != null)
                stk.push(temp.right);
        }
        return inorder;
    }

    public List<Integer> postorderIter(Node root, List<Integer> postorder) {
        Stack<Node> stk1 = new Stack<>();
        Stack<Node> stk2 = new Stack<>();
        Node temp = root;
        stk1.push(root);
        while (!stk1.isEmpty()) {
            temp = stk1.pop();

            stk2.push(temp);

            if(temp.left != null) stk1.push(temp.left);
            if(temp.right != null) stk1.push(temp.right);
        }

        while(!stk2.isEmpty()) {
            postorder.add(stk2.pop().data);
        }
        return postorder;
    }

    public List<Integer> postorderIter1Stk(Node root, List<Integer> postorder) {
        Stack<Node> stk = new Stack<>();
        Node curr = root;
        while(curr != null || !stk.isEmpty()) {
            if(curr != null) {
                stk.push(curr);
                curr = curr.left;
            } else {
                Node rightPtr = stk.peek().right;

                if(rightPtr == null) {
                    rightPtr = stk.pop();
                    postorder.add(rightPtr.data);

                    while (!stk.isEmpty() && rightPtr == stk.peek().right) {
                        //rightPtr = stk.peek(); stk.pop();
                        rightPtr = stk.pop();
                        postorder.add(rightPtr.data);
                    }
                } else {
                    curr = rightPtr;
                }
            }
        }
        return postorder;
     } 

     class Pair {
        Node node;
        int rank;

        public Pair(Node node, int rank) {
            this.node = node;
            this.rank = rank;
        }
     }

     public void allTraversals(
        Node root,
        List<Integer> pre,
        List<Integer> in,
        List<Integer> post

     ) {
        if(root == null) return;

        Stack<Pair> stk = new Stack<>();
        stk.push(new Pair(root, 1));

        while (!stk.isEmpty()) {
            Pair pair = stk.pop();

            if(pair.rank == 1) {
                pre.add(pair.node.data);
                pair.rank++;
                stk.push(pair);

                if(pair.node.left != null) {
                    stk.push(new Pair(pair.node.left, 1));
                }
            } else if(pair.rank == 2) {
                in.add(pair.node.data);
                pair.rank++;
                stk.push(pair);

                if(pair.node.right != null) stk.push(new Pair(pair.node.right, 2));
            } else {
                post.add(pair.node.data);
            }
        }

        return;
    }

    public static Node generateTree(Node[] arr) {
        for (int i = 0; i < arr.length; i++) {
            Node curr = arr[i];

            if (curr == null)
                continue;

            int leftIdx = i * 2 + 1;
            int rightIdx = i * 2 + 2;

            curr.left = (leftIdx < arr.length) ? arr[leftIdx] : null;
            curr.right = (rightIdx < arr.length) ? arr[rightIdx] : null;
        }

        return arr[0];
    }

    public static void main(String[] args) {
        Example example = new Example();
        Node[] nodes = {
                example.new Node(1),
                example.new Node(2),
                example.new Node(3),
                example.new Node(4),
                example.new Node(5),
                example.new Node(6)
        };

        Node root = generateTree(nodes);
        // List<Integer> preorder = new ArrayList<>();
        // example.preorderIter(root, preorder);
        // System.out.println(preorder);

        List<Integer> preorder = new ArrayList<>();
        example.preorder(root, preorder);
        System.out.println(preorder);

        // List<Integer> inorder = new ArrayList<>();
        // example.inorder(root, inorder);
        // System.out.println(inorder);

        // List<Integer> postorder = new ArrayList<>();
        // example.postorder(root, postorder);
        // System.out.println(postorder);

        // List<Integer> levelOrder = new ArrayList<>();
        // example.levelOrderTraversal(root, levelOrder);
        // System.out.println(levelOrder);

    }
}
