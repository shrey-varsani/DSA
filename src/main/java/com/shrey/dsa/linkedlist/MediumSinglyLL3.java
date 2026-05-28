package com.shrey.dsa.linkedlist;

import java.util.ArrayList;

public class MediumSinglyLL3 {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static Node segragateOddEvenBrute(Node head) {
        ArrayList<Integer> list = new ArrayList<>();
        Node temp = head;

        while(temp != null && temp.next != null) {
            list.add(temp.data);
            temp = temp.next.next;
        }

        if(temp != null) list.add(temp.data); 

        temp = head.next;
        while(temp != null && temp.next != null) {
            list.add(temp.data);
            temp = temp.next.next;
        }

        if(temp != null) list.add(temp.data); 

        int i=0;
        temp = head;
        while(temp != null) {
            temp.data = list.get(i++);
            temp = temp.next;
        }

        return head;
    }

    static Node segragateOddEvenBetter(Node head) {
        Node odd = head;
        Node even = head.next;
        Node evenHead = even;
        
        while(even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
    }

    // static void segragateOddEvenBrute(Node head) {
    //     Node oddHead = new Node(-1), oddTail = oddHead;
    //     Node evenHead = new Node(-1), evenTail = evenHead;

    //     Node curr = head, temp;
    //     while(curr != null) {
    //         curr = temp;
    //     }
    // }

    static void printList(Node head) {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    static Node reverseListIter(Node head) {
        Node prev = null, curr = head;

        while(curr != null) {
            Node Next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = Next;
        }

        return prev;
    }

    static Node reverseListRecur(Node head) {
        if(head == null || head.next == null) return head;

        Node revHead = reverseListRecur(head.next);
        
        head.next.next = head;
        head.next = null;

        return revHead;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        printList(a);
        Node segHead = segragateOddEvenBrute(a);
        printList(segHead);
    }
}
