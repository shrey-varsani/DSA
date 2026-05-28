package com.shrey.dsa.linkedlist;

public class MediumSinglyLL2 {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static boolean hasCycle(Node head) {
        Node fast = head, slow = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) return true;
        }

        return false;
    }

    static void breakLoop(Node head) {
        Node stNodeCycle = getStNodeCycle(head);
        Node temp = stNodeCycle;
        while(temp.next != stNodeCycle) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
    }

    static Node getStNodeCycle(Node head) {
        Node slow = head, fast = head;
        boolean hasCycle = false;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(fast == slow) {
                hasCycle = true;
                break;
            } 
        }

        if(!hasCycle) return null;

        slow = head;
        while(slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        // slow => starting point of cycle
        return slow;
    }

    static int lengthOfCycle(Node head) {
        Node stNodeCycle = getStNodeCycle(head);

        Node fast = stNodeCycle;
        int count = 0;

        while(fast.next != stNodeCycle) {
            count++;
            fast = fast.next;
        }

        return count + 1;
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

        printList(a);
    }
}
