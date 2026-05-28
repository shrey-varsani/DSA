package com.shrey.dsa.binaryTrees;

// Removed invalid import and kept local Node definition
import java.util.*;

public class HeightQues {
    static int diameter = 0;
    static int maxSum = Integer.MIN_VALUE;

    public static int height(Node root) {
        if(root == null) return 0;

        int h = 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        h = Math.max(h, Math.max(leftHeight, rightHeight));
        return h + 1;
    }

    public static int heightForDiameter(Node root) {
        if(root == null) return 0;
        int left = heightForDiameter(root.left);
        int right = heightForDiameter(root.right);

        diameter = Math.max(diameter, left + right);
        return Math.max(left, right) + 1;
    }

    static int diameterOfTree(Node root) {
        diameter = 0;
        heightForDiameter(root);
        return diameter;
    }

    static int maxSumPath(Node root) {
        // include the current node or do not include 
        dfs(root);
        return maxSum;
    }

    static int dfs(Node node) {
        if(node == null) return 0;

        // compare with 0 => if -ve is contributed => take 0
        // since it's -ve we will not take for maxPathSum 
        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));

        // just for updation in maxSumPath method 
        maxSum = Math.max(maxSum, right + left + node.data);

        // main thing to return => one side for next calculations in recursion
        return Math.max(left, right) + node.data;
    }

    public static Node generateTree(int[] arr, int data) {
        if(data >= arr.length) return null;

        Node root = new Node(arr[data]);
        root.left = generateTree(arr, data * 2 + 1);
        root.right = generateTree(arr, data * 2 + 2);

        return root;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        Node root = generateTree(arr, 0);
        
        System.out.println(diameterOfTree(root));
    }

    static void preOrder(Node root) {
        if(root == null) return;

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static void postOrder(Node root) {
        if(root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    static void inOrder(Node root) {
        if(root == null) return;

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    static void levelOreder(Node root) {
        Queue<Node> que = new LinkedList<>();
        que.offer(root);

        while(!que.isEmpty()) {
            // all nodes at current level
            int currLevelSize = que.size();

            for(int i=0; i<currLevelSize; i++) {
                Node curr = que.poll();
                System.out.print(curr.data + " ");

                if(curr.left != null) que.offer(curr.left);
                if(curr.right != null) que.offer(curr.right);
            }
        }
    }
}
