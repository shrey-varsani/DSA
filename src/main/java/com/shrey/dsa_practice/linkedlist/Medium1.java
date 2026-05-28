package com.shrey.dsa_practice.linkedlist;

public class Medium1 {
    public static Node getMid(Node head) {
        Node slow = head, fast = head;

        while(fast != null && fast.next != null) {  // right mid
            // fast.next != null && fast.next.next != null  => left mid
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static Node reverseList(Node head) {
        Node prev = null, curr = head;
        while(curr != null) {
            Node Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }

        return prev;
    }

    public static Node reverseListRecur(Node head) {
        if(head == null || head.next == null) return head;
        Node newHead = reverseList(head.next);      // 1 -> 2 => 2 -> 1

        head.next.next = head;
        head.next = null;

        return newHead;
    }
}
