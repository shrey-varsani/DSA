package com.shrey.dsa.binarySearchTrees;

import java.util.*;

public class Search {

    public static Node findTarget(Node root, int target) {
        Node curr = root;
        while(curr != null && curr.data != target) {
            curr = (curr.data < target) ? curr.right : curr.left;
        }

        return curr;      // target was not founded, at this point curr will become null
    }

    public static int[] minMax(Node root) {
        int max = root.data, min = root.data;
        Node curr = root;

        while(curr.left != null) {
            curr = curr.left;
        }

        min = curr.data;

        curr = root;
        while(curr.right != null) {
            curr = curr.right;
        }

        max = curr.data;

        return new int[]{min, max};
    }
    public static void main(String[] args) {
        Node eight = new Node(8);
        Node five = new Node(5);
        Node twelve = new Node(12);
        Node four = new Node(4);
        Node seven = new Node(7);
        Node ten = new Node(10);
        Node fourteen = new Node(14);
        Node six = new Node(6);
        Node thirteen = new Node(13);

        eight.left = five;
        eight.right = twelve;

        five.left = four;
        five.right = seven;

        twelve.left = ten;
        twelve.right = fourteen;

        seven.left = six;

        fourteen.left = thirteen;

        levelOrder(eight);
        System.out.println();
        System.out.println(findTarget(eight, ten.data).data);

        for(int res: minMax(eight)) {
            System.out.print(res + " ");
        }
    }

    public static void preorder(Node root) {
        if(root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void levelOrder(Node root) {
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while(!que.isEmpty()) {
            int size = que.size();

            for(int i=0; i<size; i++) {
                Node curr = que.poll();

                System.out.print(curr.data + " ");

                if(curr.left != null) que.offer(curr.left);
                if(curr.right != null) que.offer(curr.right);
            }
        }

        return;
    }
}
