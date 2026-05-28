/*
 Rotate the linked list by k nodes.

Delete alternate nodes in a linked list.

Pairwise swap elements of a linked list.

Sort a linked list containing 0s, 1s, and 2s.

Add two numbers represented by linked lists.

Remove the Nth node from the end in one pass (two-pointer technique).

Flatten a linked list where each node has a child pointer (multi-level).

Reorder list: L₀ → L₁ → L₂ → ... → Lₙ becomes L₀ → Lₙ → L₁ → Lₙ₋₁ → ...

Split a linked list into two halves.

Detect and remove duplicates without using extra space.

 */
package com.shrey.dsa.linkedlist.SLL_Practice;

import java.util.*;

public class AllHard {
    public static class Node {
        int data;
        Node next;
        Node random;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node rotateListByK(Node head, int k) {
        if(head == null || head.next == null || k == 0) return head;

        int len = 1;
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
            len++;
        }

        k = k % len;
        temp.next = head;       // creating circular list

        int steps = len - k - 1;
        Node newTail = head;
        for(int i=0; i<steps; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;     // storing new head
                                        // before connecting to null
        newTail.next = null;             // connecting tail to null
        return newHead;
    }

    static Node randomPointerList(Node head) {
        Node newList = head;
        Node oldPtr = head;
        Node newPtr = newList;


        Map<Node, Node> map = new HashMap<>();

        while(oldPtr != null) {
            Node copyNode = new Node(oldPtr.data);
            map.put(oldPtr, copyNode);

            newPtr.next = copyNode;
            oldPtr = oldPtr.next;
            newPtr = newPtr.next;
        }

        oldPtr = head; newPtr = newList;

        while(oldPtr != null) {
            /*
            Need random pointer of oldPtr to access the random
            pointer of newPtr

            accessing using hashmap stored node
             */
            
            newPtr.random = map.get(oldPtr.random);
            oldPtr = oldPtr.next;
            newPtr = newPtr.next;
        }

        return newList;
    }

    static Node addTwoNumbers(Node num1, Node num2) {
        Node head1 = num1, head2 = num2;
        Node temp = new Node(-1);
        Node curr = temp;

        head1 = reverseListIter(num1);
        head2 = reverseListIter(num2);

        int carry = 0;
        while(head1 != null || head2 != null || carry != 0) {
            int val1 = head1 != null ? head1.data : 0;
            int val2 = head2 != null ? head2.data : 0;

            int sum = val1 + val2 + carry;

            carry = sum / 10;
            sum %= 10;

            curr.next = new Node(sum);
            curr = curr.next;


            // checking null condition for next iteration => addition
            head1 = (head1 != null) ? head1.next : null;
            head2 = (head2 != null) ? head2.next : null;
        }

        return reverseListIter(temp.next);
    }

    static Node sort012s(Node head) {
        Node oneHead = new Node(-1), twoHead = new Node(-1), zeroHead = new Node(-1);
        Node one = oneHead, two = twoHead, zero = zeroHead;

        Node temp = head;
        while(temp != null) {
            if(temp.data == 0) {
                zero.next = temp;
                zero = zero.next;
            } else if(temp.data == 1) {
                one.next = temp;
                one = one.next;
            } else {
                two.next = temp;
                two = two.next;
            }

            temp = temp.next;
        }

        two.next = null;
        one.next = null;        // no need of this but it's ok

        zero.next = oneHead.next;
        one.next = twoHead.next;

        return zeroHead.next;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        a.next = b;
        b.next = c;
        c.next = d;

        //printList(a);

        Node e = new Node(6);
        Node f = new Node(7);
        Node g = new Node(8);

        e.next = f;
        f.next = g;

        Node head = addTwoNumbers(a, e);
        printList(head);
    }

    static void printList(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null ");
    }

    static int lengthOfList(Node head) {
        int count = 0;
        if(head == null) return 0;
        Node temp = head;
        while(temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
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

    static Node getNthFromLast(Node head, int k) {
        //Node temp = head;
        if(head == null) return null;

        Node slow = head, fast = head;
        for(int i=0; i<k; i++) {
            if(fast == null) return null;       // invalid k
            fast = fast.next;
        }

        while(fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
}
