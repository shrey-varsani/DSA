package com.shrey.dsa.linkedlist;

import java.util.*;

public class DoublyLL2 {
    public static class Node {
        int data;
        Node prev, next;

        public Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }

        public Node(int data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    static Node removeAllOccurencesFirst(Node head, int k) {
        Node curr = head;

        while(curr != null) {
            if(curr.data == k) {
                // head has k
                if(curr == head) {
                    head = curr.next;

                    if(head != null) {
                        head.prev = null;
                    }
                }

                // any node other than head
                Node Prev = curr.prev;
                Node Next = curr.next;

                if(Prev != null) {
                    Prev.next = Next;
                }
                if(Next != null) {
                    Next.prev = Prev;
                }

                curr = Next;
            } else {
                curr = curr.next;
            }
        }

        return head;
    }

    static Node removeAllOccurences(Node head, int k) {
        Node curr = head;
        while(curr != null) {

            // find for matched node
            if(curr.data == k) {
                // if head

                if(curr == head) {
                    // shift head

                    head = curr.next;

                    // update prev pointer of head
                    if(head != null) {
                        head.prev = null;
                    } 
                }

                // not head
                // remove somewhere between nodes 

                // swap pointers 
                else {
                    curr.prev.next = curr.next;

                    // check for next as we can't update pointer
                    // of null

                    if(curr.next != null) {
                        curr.next.prev = curr.prev;
                    }
                }
            }
            curr = curr.next;
        }

        return head;
    }

    static List<List<Integer>> pairOfSum(Node head, int target) {
        
        // list is sorted
        List<List<Integer>> res = new ArrayList<>();

        Node start = head;
        Node end = head;
        while(end.next != null) {
            end = end.next;
        }
        while(start != null && end != null && start != end && start.prev != end) {
            int sum = start.data + end.data;
            if(sum == target) {
                res.add(Arrays.asList(start.data, end.data));
    
                // go for next search
                start = start.next;
                end = end.prev;
            } else if(sum < target) {
                start = start.next;
    
                // go for greater value
            } else {
                end = end.prev;
    
                // go for lesser value
            }
        }
        return res;
    }

    static Node removeDuplicates(int[] arr) {

        // 1 1 2 1 3 1 4 5 1     => 1 2 3 4 5 
        // list is sorted

        Node head = arrToLL(arr);
        Node temp = head;

        while(temp != null && temp.next != null) {
            if(temp.data == temp.next.data) {
                Node nextNode = temp.next.next;

                temp.next = nextNode;
                if(nextNode != null) {
                    nextNode.prev = temp;
                }
            } else {
                temp = temp.next;
            }
        }

        return head;
    }

    static void printListFromArr(int[] arr) {
        Node head = arrToLL(arr);
        
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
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
        // Node a = new Node(1);
        // Node b = new Node(2);
        // Node c = new Node(4);
        // Node d = new Node(5);
        // Node e = new Node(6);
        // Node f = new Node(8);
        // Node g = new Node(9);

        // a.next = b;
        // b.prev = a;

        // b.next = c;
        // c.prev = b;

        // c.next = d;
        // d.prev = c;

        // d.next = e;
        // e.prev = d;

        // e.next = f;
        // f.prev = e;

        // f.next = g;
        // g.prev = f;
        // printList(a);

        // // Node x = removeAllOccurences(a, 2);
        // // printList(x);

        // // 1 2 4 5 6 8 9
        // for(List<Integer> ans : pairOfSum(a, 7)) {
        //     System.out.println(ans);
        // }

        int[] arr = {1, 1, 2, 2, 2, 2, 4, 5, 5};
        //printListFromArr(arr);
        Node ans = removeDuplicates(arr);
        printList(ans);
    }

    static Node arrToLL(int[] arr) {
        Node head = new Node(arr[0]);

        Node temp = head;
        for(int i=1; i<arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }

        return head;
    }
}
