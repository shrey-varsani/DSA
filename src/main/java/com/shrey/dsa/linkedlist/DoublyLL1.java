package com.shrey.dsa.linkedlist;

public class DoublyLL1 {
    public static class Node {
        int data;
        Node prev, next;

        public Node(int data, Node next, Node prev) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
        
        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    static Node deleteHead(Node head) {
        if(head == null || head.next == null) return null;

        head = head.next;
        head.prev = null;

        return head;
    }

    static Node deleteLastNode(Node head) {
        if(head == null || head.next == null) return null;

        Node temp = head;

        while(temp.next != null) {
            temp = temp.next;
        }

        temp.prev.next = null;
        temp.prev = null;

        return head;
    }

    static Node insertBeforeHead(Node head, int n) {
        Node add = new Node(n);

        if(head == null) return add;
        
        add.next = head;
        head.prev = add;

        head = add;

        return head;
    }

    static Node insertAtEnd(Node head, int n) {
        Node add = new Node(n);
        if(head == null) {
            return add;
        }

        if(head.next == null) {
            head.next = add;
            return head;
        }

        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = add;
        add.prev = temp;

        return head;
    }

    static void printList(Node head) {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    static Node reverseDLLIter(Node head) {
        if(head == null || head.next == null) return head;

        Node prev = null, curr = head;

        while(curr != null) {
            prev = curr.prev;

            curr.prev = curr.next;
            curr.next = prev;

            prev = curr;
            curr = curr.prev;
        }

        return prev;
    }

    static Node reverseDLLRecur(Node head) {
        if(head == null) return head;

        Node temp = head.next;
        head.next = head.prev;
        head.prev = temp;

        if(head.prev == null) return head;

        return reverseDLLRecur(head.prev);
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;

        //printList(a);

        //a = insertBeforeHead(a, 0);
        //printList(a);

        a = reverseDLLRecur(a);
        printList(a);
    }
}
