package com.shrey.dsa.linkedlist.SLL_Practice;

/*

Write a function to create a singly linked list from an array.

Write a function to print a linked list in the format 1 -> 2 -> 3 -> null.

Count the number of nodes in a linked list.

Find the sum of all elements in a linked list.

Find the maximum and minimum value in a linked list.

Search for a specific element in the linked list (return true/false).

Insert a node at the beginning, end, and at a given position.

Delete a node from the beginning, end, or specific position.

Find the middle element of the linked list.

Check if the linked list has an even or odd number of nodes.
 */
public class AllEasy {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    static int noOfNodes(Node head) {
        int count = 0;
        Node temp = head;

        if (head == null)
            return 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    static int sumOfAllNodes(Node head) {
        int sum = 0;
        Node temp = head;
        if (head == null)
            return 0;
        while (temp != null) {
            sum += temp.data;
            temp = temp.next;
        }

        return sum;
    }

    static Node[] maxAndMin(Node head) {
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        Node curr = head;
        while (curr != null) {
            max = Math.max(max, curr.data);
            min = Math.min(min, curr.data);

            curr = curr.next;
        }

        return new Node[] { new Node(max), new Node(min) };
    }

    static boolean searchforNode(Node head, int x) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == x)
                return true;
            temp = temp.next;
        }

        return false;
    }

    static Node insertAtBeginning(Node head, int x) {
        Node newNode = new Node(x);

        if (head == null)
            return newNode;

        newNode.next = head;
        head = newNode;

        return head;
    }

    static Node insertAtEnd(Node head, int x) {
        Node newNode = new Node(x);
        Node temp = head;

        if (head == null)
            return newNode;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        return head;
    }

    static Node insertAtGivenPosition(Node head, int pos, int x) {
        Node temp = head;

        Node addNode = new Node(x);
        int cnt = 0;
        if (head == null)
            return addNode;

        if (pos == 0) {
            addNode.next = head;
            head = addNode;
            return head;
        }

        while (temp != null && cnt < pos - 1) {
            cnt++;
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position!!");
            return addNode;
        }

        addNode.next = temp.next;
        temp.next = addNode;

        return head;
    }

    static Node getMid(Node head) {
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null ");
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
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        Node head = arrToLL(arr);
        // printList(head);
        // System.out.println(sumOfAllNodes(head));

        // Node[] ans = maxAndMin(head);
        // for(Node node: ans) {
        // System.out.print(node.data + " ");
        // }

        // System.out.println(searchforNode(head, 7));

        // head = insertAtGivenPosition(head, 4, 55);

        System.out.println(getMid(head).data);

        // position 4 => head of linked list
        printList(head);

        if (noOfNodes(head) % 2 == 0) {
            System.out.println("List has even number of nodes");
        } else {
            System.out.println("List has odd number of nodes");
        }

        Node three = new Node(3);
        Node two = new Node(2, three);
        Node one = new Node(1, two);
        // printList(one);
    }

    static Node arrToLL(int[] arr) {
        Node head = new Node(arr[0]);

        Node temp = head;
        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }

        return head;
    }
}
