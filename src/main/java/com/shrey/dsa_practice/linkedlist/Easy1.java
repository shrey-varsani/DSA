package com.shrey.dsa_practice.linkedlist;

public class Easy1 {

    public static Node insertHead(Node root, int data) {
        Node add = new Node(data);

        if(root == null) return add;
        add.next = root;

        root = add;
        return root;
    }

    public static Node deleteHead(Node head) {
        if(head == null || head.next == null) {
            return head;
        }

        head = head.next;
        
        return head;
    }

    public static Node deleteNode(Node head, Node node) {
        if(node == null) return head;
        if(head == null) return null;

        node.data = node.next.data;
        node.next = node.next.next;

        return head;
    }

    public static int lengthOfList(Node head) {
        if(head == null) return 0;
        int cnt = 0;
        while(head != null) {
            cnt++;
            head = head.next;
        }

        return cnt;
    }

    public static boolean searchInList(Node head, int x) {
        if(head == null) return false;

        if(head.data == x) return true;
        Node curr = head;
        while(curr != null) {
            if(curr.data == x) return true;

            curr = curr.next;
        }

        return false;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        printList(a);

        // a = insertHead(a, 67);
        // printList(a);

        // a = deleteHead(a);
        // printList(a);

        // a = deleteNode(a, d);
        // printList(a);

        // System.out.println(lengthOfList(a));

        System.out.println(Medium1.getMid(a).data);
        a = Medium1.reverseList(a);
        printList(a);
    }

    public static void printList(Node head) {
        while(head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }
}
