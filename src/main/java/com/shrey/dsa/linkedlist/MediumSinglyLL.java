package com.shrey.dsa.linkedlist;

public class MediumSinglyLL {

    public static class Node {
        int data;
        Node next;

        public Node(int data) { this.data = data; }
    }

    static Node getMid(Node head) {      // left mid
        Node fast = head, slow = head;

        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static Node deleteMidNode(Node head) {
        Node temp = head;

        // 1 -> 2 -> 3 -> 4 -> 5 -> null
        Node mid = getMid(head);
        while(temp.next != mid) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;
    }

    static Node reverseListItr(Node head) {
        Node curr = head;
        Node prev = null;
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

    static boolean isPalindrome(Node head) {
        // get left mid
        // get next to mid
        // start from iteration from that and from start
        // check all nodes values 

        Node mid = getMid(head);
        Node midNext = mid.next;

        Node newHeadMid = reverseListItr(midNext);
        Node first = head;
        Node second = newHeadMid;

        while(second != null) {
            if(second.data != first.data) return false;

            second = second.next;
            first = first.next;
        }

        return true;
    }

    static boolean hasLoop(Node head) {
        Node fast = head, slow = head;

        while(fast != null && fast.next != null) {

            // fast => for even && fast.next => odd
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow) return true;
        }

        return false;
    }

    static void printList(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(head.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(1);
        Node d = new Node(1);
        Node e = new Node(2);
        Node f = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        
        System.out.println(isPalindrome(a));
    }
}
