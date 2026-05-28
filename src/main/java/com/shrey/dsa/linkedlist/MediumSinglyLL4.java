package com.shrey.dsa.linkedlist;

import java.util.*;

public class MediumSinglyLL4 {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static Node sortListBrute(Node head) {
        Node temp = head;
        List<Integer> list = new ArrayList<>();

        while(temp != null) {
            list.add(temp.data);
            temp = temp.next;
        }

        Collections.sort(list);
        temp = head;

        int i = 0;
        while(temp != null) {
            temp.data = list.get(i++);
            temp = temp.next;
        }

        return head;
    }

    static Node sortList(Node head) {
        if(head == null || head.next == null) return head;
        Node leftHead = head;
        // merge sort on list

        // find middle
        Node mid = getMid(head);
        Node rightHead = mid.next;
        mid.next = null;

        Node left = sortList(leftHead);
        Node right = sortList(rightHead);

        return mergeTwoSortedLists(left, right);
    }

    static Node getMid(Node head) {
        if(head == null || head.next == null) return head;
        Node slow = head, fast = head;
        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // 1 2 3 4 5 6
    static Node mergeTwoSortedLists(Node headA, Node headB) {
        Node A = headA;
        Node B = headB;
        Node temp = new Node(-1);
        Node start = temp;

        while(A != null && B != null) {
            if(A.data < B.data) {
                temp.next = A;
                A = A.next;
            } else {
                temp.next = B;
                B = B.next;
            }

            temp = temp.next;
        }

        if(A != null) temp.next = A;
        if(B != null) temp.next = B;

        return start.next;
    }

    static Node sortList012(Node head) {
        if(head == null || head.next == null) return head;

        int zero = 0, one = 0, two = 0;
        Node temp = head;
        while(temp != null) {
            if(temp.data == 0) zero++;
            else if(temp.data == 1) one++;
            else two++;

            temp = temp.next;
        }

        temp = head;
        while(temp != null) {
            if(zero != 0) {
                temp.data = 0;
                zero--;
            } else if(one != 0) {
                temp.data = 1;
                one--;
            } else {
                temp.data = 2;
                two--;
            }

            temp = temp.next;
        }
        return head;
    }

    static Node sortList012Optimal(Node head) {
        Node zeroHead = new Node(-1);
        Node oneHead = new Node(-2);
        Node twoHead = new Node(-3);

        Node zero = zeroHead, one = oneHead, two = twoHead;

        Node curr = head;
        while(curr != null) {
            if(curr.data == 0) {
                zero.next = curr;
                zero = zero.next;
            } else if(curr.data == 1) {
                one.next = curr;
                one = one.next;
            } else {
                two.next = curr;
                two = two.next;
            }
            curr = curr.next;
        }

        zero.next = (oneHead.next != null) ? oneHead.next : twoHead.next;
        
        one.next = twoHead.next;
        two.next = null;

        return zeroHead.next;
    }

    static Node addOne(Node head) {
        // the result should be in nodes order not numbers order
        head = reverseList(head);
        Node temp = new Node(-1);
        Node curr = temp;

        // 456 =>  4 -> 5 -> 6   => 6 -> 5 -> 4
        int carry = 1;
        while(head != null || carry != 0) {
            int val = (head != null) ? head.data : 0;

            int sum = val + carry;

            carry = sum/ 10;
            sum %= 10;

            curr.next = new Node(sum);
            curr = curr.next;

            if(head != null) head = head.next;
        }
        return reverseList(temp.next);
    }

    static Node addTwoNumbers(Node first, Node second) {

        // the result should be in the right order of numbers
        // that's why we reverese all nodes before logic 
        // and after the iteration

        first = reverseList(first);
        second = reverseList(second);
        Node temp = new Node(-1);
        Node curr = temp;

        int carry = 0;
        while(first != null || second != null || carry != 0) {
            int val1 = (first != null) ? first.data : 0;
            int val2 = (second != null) ? second.data : 0;

            int sum = val1 + val2 + carry;
            // carry
            carry = sum / 10;
            sum %= 10;      // to put last digit

            curr.next = new Node(sum);
            curr = curr.next;

            // increment of nodes
            first = (first != null) ? first.next : null;
            second = (second != null) ? second.next : null;
        }

        return reverseList(temp.next);
    }

    static Node reverseList(Node head) {
        Node curr = head, prev = null;
        while(curr != null) {
            Node Next = curr.next;

            curr.next = prev;
            prev = curr;
            curr = Next;
        }

        return prev;
    }
    public static void main(String[] args) {
        // Node a = new Node(1);
        // Node b = new Node(2);
        // Node c = new Node(1);
        // Node d = new Node(0);
        // Node e = new Node(0);
        // Node f = new Node(1);
        // Node g = new Node(2);

        // a.next = b;
        // b.next = c;
        // c.next = d;
        // d.next = e;
        // e.next = f;
        // f.next = g;

        // printList(a);
        // a = sortList012Optimal(a);
        // printList(a);

        //a = sortListBrute(a);
        //printList(a);

        Node a = new Node(1);
        Node b = new Node(6);
        Node c = new Node(7);

        a.next = b;
        b.next = c;

        //Node one = new Node(1);
        //Node ans = addTwoNumbers(a, one);
        Node res = addOne(a);
        //printList(ans);
        printList(res);
    }

    static Node intersectionOfTwoLists(Node A, Node B) {
        int lenA = 0, lenB = 0;
        Node slow = A, fast = B;

        // slow => A, fast => B

        while(slow != null) {
            lenA++;
            slow = slow.next;
        }

        while(fast != null) {
            lenB++;
            fast = fast.next;
        }

        slow = A; fast = B;
        int diff = Math.abs(lenA - lenB);

        if(lenA > lenB) {
            for(int i=0; i<diff; i++) {
                slow = slow.next;
            }
        } else {
            for(int i=0; i<diff; i++) {
                fast = fast.next;
            }
        }

        while(fast != null && slow != null) {
            if(fast == slow) return slow;   // or return fast
            fast = fast.next;
            slow = slow.next;
        }

        // no intersection 
        return null;
    }

    static Node intersectionOfTwoLists2(Node A, Node B) {
        Node headA = A, headB = B;

        while(headA != headB) {
            headA = (headA == null) ? B : headA.next;
            headB = (headB == null) ? A : headB.next;
        }

        return headA;
    }

    static Node insertNode(Node head, int val) {
        Node newNode = new Node(val);
        
        if(head == null) {
            head = newNode;
            return head;
        }
        
        Node temp = head;
        while(temp.next != null) temp = temp.next;
        
        temp.next = newNode;
        return head;
    }

    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}
