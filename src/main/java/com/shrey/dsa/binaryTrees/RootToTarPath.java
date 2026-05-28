package com.shrey.dsa.binaryTrees;

import java.util.*;

public class RootToTarPath {
    public List<Integer> rootToLeaf(Node root, int target) {
        List<Integer> res = new ArrayList<>();

        if(root == null) return res;
        canBeInPath(root, res, target);
        return res;
    }

    public boolean canBeInPath(Node node, List<Integer> res, int target) {
        if(node == null) return false;

        res.add(node.data);
        if(node.data == target) {
            return true;
        }

        if(canBeInPath(node.left, res, target) || canBeInPath(node.right, res, target)) return true;

        res.remove(res.size() - 1);
        return false;
    }

    public List<List<Integer>> rootToLeaf(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;

        dfs(root, new ArrayList<>(), res);
        return res;
    }

    public void dfs(Node node, List<Integer> currPath, List<List<Integer>> res) {
        if(node == null) return;

        currPath.add(node.data);

        if(node.left == null && node.right == null) {
            res.add(new ArrayList<>(currPath));
        } else {
            dfs(node.left, currPath, res);
            dfs(node.right, currPath, res);
        }

        currPath.remove(currPath.size() - 1);
    }

    public Node LCA(Node root, Node x, Node y) {
        if(root == null || root ==  x || root == y) return root;
        // lCA => Lowest common ancestor

        Node left = LCA(root.left, x, y);
        Node right = LCA(root.right, x, y);

        if(left != null && right != null) return root;
        else if(left == null) return right;
        else return left;
    }
}
