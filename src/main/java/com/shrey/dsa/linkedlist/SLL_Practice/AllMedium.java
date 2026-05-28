/*

Reverse a singly linked list (iterative & recursive versions).

Remove duplicates from a sorted linked list.

Remove duplicates from an unsorted linked list.

Merge two sorted linked lists into one sorted list.

Find the nth node from the end of the linked list.

Detect a loop in the linked list (Floyd’s cycle detection).

Remove a loop, if present.

Find intersection point of two linked lists.

Check if a linked list is a palindrome.

Segregate even and odd nodes (odd first, even later).
*/
package com.shrey.dsa.linkedlist.SLL_Practice;

import java.util.HashSet;

public class AllMedium {
    
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    static Node reverseListIter(Node head) {
        Node curr = head, prev = null;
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

    static Node removeDuplicatesFromSorted(Node head) {
        Node temp = head;
        while(temp != null && temp.next != null) {
            if(temp.data == temp.next.data) {
                temp.next = temp.next.next;
            }

            temp = temp.next;
        }

        return head;
    }

    static Node removeDuplicatedFromUnsortedHashSet(Node head) {
        HashSet<Integer> set = new HashSet<>();

        Node temp = head;
        Node prev = null;
        while(temp != null) {
            if(set.contains(temp.data)) {
                prev.next = temp.next;
            } else {
                set.add(temp.data);
                prev = temp;
            }
        }

        return head;
    }

    static Node removeDuplicatesFromUnsortedMain(Node head) {
        Node temp = head;
        
        while(temp != null) {
            Node curr = temp;

            while(curr.next != null) {
                if(curr.next.data == temp.data) {
                    curr.next = curr.next.next;
                } else {
                    curr = curr.next;
                }
            }

            temp = temp.next;
        }

        return head;
    }

    // 1 2 3 
    // 4 5 6 7
    static Node mergeTwoSortedLists(Node l1, Node l2) {
        Node temp = new Node(-1);
        Node curr = temp;

        while(l1 != null && l2 != null) {
            if(l1.data < l2.data) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }

            curr = curr.next;
        }
        
        if(l1 != null) {
            curr.next = l1;     // no need to use while(condition)
                                // it will work but it's unnecessary 
                                // since the remaninig head represents the whole list
        }
        if(l2 != null) {
            curr.next = l2;
        }

        return temp.next;
    }

    static Node getNthFromLast(Node head, int n) throws NullPointerException{
        if(head == null) return null;
        if(n <= 0) throw new IllegalArgumentException("Invalid Position!!!");
        Node temp = head;
        Node fast = head, slow = head;
        for(int i=0; i<n; i++) {
            // 1 2 3 4 5 6       n = 2      ans => 5
            if(fast == null) return null;       // invalid position => pos > len(list)
            fast = fast.next;
        }

        // fast at 3

        while(fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    } 

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while(fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow) return true;
        }

        return false;
    }

    static Node getStartNodeOfCycle(Node head) {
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

        if(hasCycle == false) return null;

        slow = head;
        while(slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        return slow;
    }

    static Node removeCycle(Node head) {
        Node slow = head, fast = head;
        boolean hasCycle = false;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast) {
                hasCycle = true;
                break;
            }
        }

        if(!hasCycle) return null;      // no cycle

        slow = head;
        Node prev = null;
        while(slow != fast) {
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }

        /*
         * if prev is not null => cycle doesn't start from head
         * prev.next = null;
         */
        

         // cycle doesn't start from head
        if(prev == null) {
            // slow == fast at head
            /*
            Just keep one pointer as it is(calling this as static pointer) and move other one till that moving pointer's
            next is the static pointer
             */
            // move slow/ fast
            while(fast.next != slow) {
                fast = fast.next;
            }

            fast.next = null;

        } else {
            // slow == fast not at head
            // just do prev.next = null;
            prev.next = null;
        }
        return head;
    }

    static void printList(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null ");
    }

    static Node intersectionOfTwoLists1st(Node l1, Node l2) {
        while(l2 != null) {
            Node curr = l1;
            while(curr != null) {
                if(curr == l2) {
                    return l2;
                }

                curr = curr.next;
            }

            l2 = l2.next;
        }

        return null;
    }

    static Node intersectionOfTwoLists2nd(Node l1, Node l2) {
        Node slow = l1, fast = l2;
        int len1 = 0, len2 = 0;
        

        while(l1 != null) {
            len1++;
            l1 = l1.next;
        }

        while(l2 != null) {
            len2++;
            l2 = l2.next;
        }

        int diff = Math.abs(len1 - len2);
        if(len1 > len2) {
            for(int i=0; i<diff; i++) {
                slow = slow.next;
            }
        } else {
            for(int i=0; i<diff; i++) {
                fast = fast.next;
            }
        }

        while(slow != null && fast != null) {
            if(slow == fast) return slow;

            slow = slow.next;
            fast = fast.next;
        }

        return null;        // no intersection
    }

    static Node intersectionOfTwoLists3rd(Node l1, Node l2) {
        // hashset
        HashSet<Node> set = new HashSet<>();
        while(l1 != null) {
            set.add(l1);
            l1 = l1.next;
        }

        while(l2 != null) {
            if(set.contains(l2)) {
                return l2;
            }

            l2 = l2.next;
        }

        return null;
    }

    static Node intersectionOfTwoListsBest(Node l1, Node l2) {
        Node head1 = l1, head2 = l2;
        while(head1 != head2) {
            head1 = (head1 == null) ? l2 : head1.next;
            head2 = (head2 == null) ? l1 : head2.next;
        }

        return head1;
    }

    static boolean isPalindrome(Node head) {
        Node temp = head;
        Node mid = getMid(temp);
        Node midNext = mid.next;

        Node second = reverseListIter(midNext);
        Node first = head;
        while(second != null) {
            if(first.data != second.data) return false;

            first = first.next;
            second = second.next;
        }

        return true;
    }

    static Node oddEvenLists(Node head) {
        if(head == null || head.next == null) return head;
        Node temp = head;

        Node oddHead = new Node(-1), evenHead = new Node(-1);
        Node odd = oddHead, even = evenHead;

        while(temp != null) {
            if(temp.data % 2 == 0) {
                even.next = temp;
                even = even.next;
            } else {
                odd.next = temp;
                odd = odd.next;
            }

            temp = temp.next;
        }

        even.next = null;
        odd.next = evenHead.next;

        return oddHead.next;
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
        e.next = c;

        //printList(a);
        System.out.println(hasCycle(a));

        System.out.println(getStartNodeOfCycle(a).data);
        a = removeCycle(a);
        System.out.println(hasCycle(a));
        printList(a);
    }

    static Node getMid(Node head) {
        Node slow = head, fast = head;
        while(fast.next != null & fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}
