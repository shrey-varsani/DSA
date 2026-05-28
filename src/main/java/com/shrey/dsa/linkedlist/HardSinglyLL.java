package com.shrey.dsa.linkedlist;

public class HardSinglyLL {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static Node reverseInKGroups(Node head, int k) {
        Node temp = head;
        Node prevLast = null;

        while(temp != null) {
            Node kthNode = getKthNode(temp, k);
            if(kthNode == null) {       // lesser than k nodes  
                if(prevLast != null) prevLast.next = temp;
                break;      // out from function 
            }

            Node nextTok = kthNode.next;
            kthNode.next = null;
            Node newHead = reverseList(temp);

            if(temp == head) {
                head = newHead;
            } else {
                prevLast.next = newHead;        // kthNode is the reversed head of the list and 
                                               //temp becomes the last of current segment(list of size of k nodes)
            }

            // move to next 
            // move prevLast and temp pointers
            prevLast = temp;
            temp = nextTok;         // we stored nextTok already so use it(instead of doing temp = prevLast.next)
        }

        return head;
    }

    static Node getKthNode(Node head, int k) {
        k--;
        Node temp = head;
        while(temp != null && k > 0) {
            k--;
            temp = temp.next;
        }

        return temp;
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

    static void printList(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    static Node reverseList(Node head) {
        Node prev = null, curr = head;
        while(curr != null) {
            Node Next = curr.next;
            
            curr.next = prev;
            prev = curr;
            curr = Next;
        }

        return prev;
    }
}
