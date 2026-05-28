package com.shrey.dsa.binarySearchTrees;

public class FloorAndCeil {

    public static int[] floorCeil(Node root, int target) {
        int floor = -1, ceil = -1;
        Node curr = root;
        while(curr != null) {
            if(curr.data == target) {
                return new int[] {curr.data, curr.data};
            }

            if(curr.data < target) {
                // floor => reach max as possible 
                floor = curr.data;
                curr = curr.right;
            } else {    // curr.data > target
                // reach min as possible
                ceil = curr.data;
                curr = curr.left;
            }
        }

        return new int[]{floor, ceil};
    }
    public static int getFloor(Node root, int target) {
        int res = 0;

        while(root != null) {
            if(root.data == target) return root.data;

            if(root.data < target) {
                res = root.data;
                root = root.right;
            }

            else root = root.left;
        }

        return res;
    }

    public static int getCeil(Node root, int target) {
        int res = 0;

        while(root != null && root.data != target) {

            if(root.data == target) return root.data;

            if(root.data > target) {
                res = root.data;
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return res;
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

        System.out.println(getFloor(eight, 11));
        System.out.println(getCeil(thirteen, 11));
    }
}
