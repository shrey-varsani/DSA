package com.shrey.dsa.linkedlist;

public class LLBasics {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static Node removeTail(Node head) {
        Node temp = head;

        if(head == null || head.next == null) return null;
        while(temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
        return head;
    }

    static Node removeMid(Node head) {      // 1 -> 2 -> 3 -> null
        if(head == null || head.next == null) return head;
        // taking mid => right mid here

        Node slow = head, fast = head;

        while(fast.next.next != null && fast.next.next.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return head;
    }

    static Node removeHead(Node head) {
        if(head == null || head.next == null) return null;

        head = head.next;

        return head;
    }

    static Node getRightMid(Node head) {
        Node slow = head, fast = head;

        while(fast != null && fast.next != null) {      // right mid
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static Node getLeftMid(Node head) {
        Node slow = head, fast = head;

        while(fast.next != null && fast.next.next != null) {    // left mid
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static Node removeNthFromStart(Node head, int n) {
        Node temp = head;

        if(head == null || head.next == null) return head;

        int cnt = 1;

        while(temp != null && cnt != n-1) {
            cnt++;
            if(cnt > n) return null;

            temp = temp.next;
        }

        temp.next = temp.next.next;

        return head;
    }

    static Node removeNthFromLast(Node head, int n) {       // n is from last
        //Node temp = head;

        if(head == null || head.next == null) return head;

        // 1 -> 2 -> 3 -> 4 -> 5 -> null
        // 1 -> 2 -> 3 -> 4 -> null

        // delete 4th ( 2nd last )

        Node slow = head, fast = head;

        for(int i=0; i<n; i++) {
            //slow = slow.next;
            fast = fast.next;
        }

        // slow, fast -> nth node from start
        while(fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return head;
    }

    static boolean presentInList(Node head, int val) {
        Node temp = head;

        while(temp != null) {

            if(temp.data == val) return true;
            temp = temp.next;
        }

        return false; // at this point no value is matched

        // while(temp.data != val) {

        //     if(temp == null) return false;
        //     temp = temp.next;
        // }

        // return true;
    }

    static void printList(Node head) {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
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

        // printList(a);
        // Node newHead = removeHead(a);
        // printList(newHead);

        // Node removedTail = removeTail(newHead);
        // printList(removedTail);

        // Node removedMid = removeMid(newHead);
        // printList(removedMid);

        Node x = removeNthFromStart(a, 4);
        //printList(x);

        Node z = removeNthFromLast(a, 2);
        printList(z);

    }
}
