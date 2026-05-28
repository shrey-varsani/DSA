package com.shrey.dsa.stacks_queues;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Learning1 {

    public static class StkUsingArr {
        private int[] arr;
        private int top;
        private int capacity;

        public StkUsingArr(int size) {
            arr = new int[size];
            top = -1;
            capacity = size;
        }

        public void push(int x) {
            if(isFull()) {
                System.out.println("Stack overflow!!");
                return;
            }

            arr[++top] = x;
        }

        public int peek() {
            return arr[top--];
        }

        public int pop() {
            if(isEmpty()) {
                System.out.println("Stack Underflow!!");
                return -1;
            }
            return arr[top];
        }

        public boolean isFull() {
            return top == capacity - 1;
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void printStack() {
            if(isEmpty()) {
                System.out.println("Nothing in stack!!");
                return;
            }

            for(int i=top; i>=0; i--) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static class QueUsingArr {
        private int[] que;
        private int front, rear, size, cap;

        public QueUsingArr(int cap) {
            que = new int[cap];
            front = -1;
            rear = -1;
            this.cap = cap;
        }

        public void push(int x) {
            if(size == cap) {
                System.out.println("Queue is full!!");
                System.exit(1);
            }

            if(rear == -1) {        // adding from rear pointer
                rear = 0;
                front = 0;
            } else {
                rear = (rear + 1) % cap;
            }

            que[rear] = x;
            System.out.println(x + " has been pushed in que");
            size++;
        }

        public int pop() {
            if(front == -1) {
                System.out.println("Queue is empty!!");
                System.exit(1);
            }

            int res = que[front];
            if(size == 1) {
                front = rear = -1;
            } else {
                front = (front + 1) % cap;
            }

            size--;
            return res;
        }

        public int size() {
            return size;
        }

        public void printQue() {
            if(size == 0) {
                System.out.println("Queue is empty!!");
                return;
            }

            for(int i=front; i<=rear; i++) {
                System.out.print(que[i] + " ");
            }

            System.out.println();
        }
    }

    public static class StackUsingQue {
        Queue<Integer> que1 = new LinkedList<>();
        Queue<Integer> que2 = new LinkedList<>();

        public void push(int x) {
            // que2.offer(x);

            // while(!que1.isEmpty()) {
            //     que2.offer(que1.remove());
            // }

            // Queue<Integer> temp = que1;
            // que1 = que2;
            // que2 = temp;

            que1.offer(x);
            for(int i=0; i<que1.size()-1; i++) {
                que1.offer(que1.remove());
            }
        }

        public int pop() {
            return que1.remove();
        }

        public int top() {
            return que1.element();
        }

        public boolean empty() {
            if(que1.size() == 0) return true;
            else return false;
        }

        // public void printStack() {
        //     if (que1.isEmpty()) {
        //         System.out.println("Stack is empty");
        //         return;
        //     }
        
        //     for (int x : que1) {
        //         System.out.print(x + " ");
        //     }
        //     System.out.println();
        // }

        @Override
        public String toString() {
            return que1.toString();
        }

    } 
    
    public static class QueUsingStack {
        Stack<Integer> s1 = new Stack<>();  
        Stack<Integer> s2 = new Stack<>(); // LIFO
        // queue => FIFO

        /*
         * [ 10, 20, 30, 40, 50 ]
         */

        public void Enqueue(int val) {
            // offer an element
            while(!s1.isEmpty()) {      // push elements of s1 into s2
                s2.push(s1.pop());
            }

            s1.push(val);           // append/ add val into s1

            while(!s2.isEmpty()) {      // add now every element of s2 into s2
                s1.push(s2.pop());
            }
        }
        
        public int Dequeue() {
            if(s1.isEmpty()) return -1;
            return s1.pop();
        }

        public int peek() {
            if(s1.isEmpty()) return -1;
            return s1.peek();
        }

        public boolean isEmpty() {
            return s1.isEmpty();
        }

    }
    
    public static class QueUsingStack2 {
        Stack<Integer> stk1 = new Stack<>();        // main stack to work on queue
        Stack<Integer> stk2 = new Stack<>();

        public boolean isEmpty() {
            return stk1.isEmpty();
        }

        public void enqueue(int val) {
            // add element into stack

            stk1.push(val);
        }

        public int dequeue() {
            if(!stk1.isEmpty()) {
                while(stk1.size() > 1) {
                    stk2.push(stk1.pop());
                }
            }

            if(!stk2.isEmpty()) {       // only when stk1 is empty
                return stk2.pop();
            } else {
                return -1;
            }
        }

        public int peek() {
            if(stk2.isEmpty()) {
                while(!stk1.isEmpty()) {
                    stk2.push(stk1.pop());
                }
            }

            if(stk2.isEmpty()) return -1;       // only when stk1 is empty
            return stk2.peek();
        }
    }
    
    public static class StkUsingLL {
        static class StackNode {
            int data;
            StackNode next;

            public StackNode(int data) {
                this.data = data;
                next = null;
            }
        }

        StackNode top;
        int length;
        StkUsingLL() {
            this.top = null;
            this.length = 0;
        }

        public void push(int x) {
            StackNode add = new StackNode(x);
            add.next = top;
            top = add;
            System.out.println(x + " is pushed");
            length++;
        }

        public boolean isEmpty() {
            return this.top == null;
        }

        public int pop() {
            if(this.top == null) return -1;
            int topElemet = this.top.data;
            top = this.top.next;
            return topElemet;
        }
        public int size() { return length; }

        public void printStack() {
            while(top != null) {
                System.out.println(top.data + " ");
                top = top.next;
            }

            System.out.println();
        }
    }

    public static class QueUsingLL {

        static class QueNode {
            int data;
            QueNode next;
            
            public QueNode(int data) {
            
                next = null;
                this.data = data;
            }
        }

        QueNode front = null, rear = null;
        int size = 0;

        public boolean isEmpty() {
            return size == 0;
        }

        public int peek() {
            if(isEmpty()) {
                return -1;
            }

            // return peek element don't remove it
            int topElement = this.front.data;
            return topElement;
        }

        public void Enqueue(int val) {
            QueNode add = new QueNode(val);

            if(isEmpty()) {
                front = add;
                rear = add;
            } else {
                rear.next = add;
                rear = add;
            }

            size++;
        }

        public int dequeue() {
            if(isEmpty()) return -1;
            
            int removed = front.data;
            front = front.next;

            if(front == null) {
                rear = null;
            }

            size--;
            return removed;
        }
        
    }

    public static class MinStackBrute {

        int min = Integer.MAX_VALUE;
        private Stack<int[]> stk;       // to keep track of min also
        public MinStackBrute() {
            stk = new Stack<>();
        }

        public void push(int val) {
            if(stk.isEmpty()) {
                stk.push(new int[]{val, val});      // new val is min also
                return;
            }

            min = Math.min(min, val);   // find between curr min value and 
                                            // adding value
            stk.push(new int[]{val, min});
        }

        public void pop() {
            stk.pop();      // pop the pair
        }

        public int top() {
            return stk.pop()[0];    // element is [0] of the pair
        }

        public int getMin() {
            return stk.peek()[1];
        }

    }

    public static class MinStack {
        private Stack<Integer> st;
        private int min;

        public MinStack() {
            st = new Stack<>();
        }

        public void push(int val) {
            if(st.isEmpty()) {
                st.push(val);
                min = val;
                return;
            }

            if(val > min) {
                st.push(val);
            }
        }

        public void pop() {
            if(st.isEmpty()) return;

            int x = st.pop();
            if(x < min) {
                min = 2 * min - x;
            }
        }

        public int top() {
            if(st.isEmpty()) return -1;

            int x = st.peek();
            if(min < x) return x;

            return min;
        }

        public int getMin() {
            return min;
        }
    }
    public static void main(String[] args) {
        // StkUsingArr stack = new StkUsingArr(5);
        // stack.push(34);
        // stack.push(67);
        // stack.push(3);
        // stack.printStack();


    //    StackUsingQue que = new StackUsingQue();
    //    que.push(1);
    //    que.push(2);
    //    que.push(3);
    //    que.push(4);

    //    System.out.println(que.toString());
        
        // StkUsingLL stk = new StkUsingLL();
        // stk.push(10);
        // stk.push(20);
        // stk.push(25);
        // //System.out.println(stk.pop());
        // System.out.println(stk.size());
        // System.out.println(stk.isEmpty());
        // stk.push(30);
        // stk.printStack();

        // Queue<Integer> que = new LinkedList<>();
        Stack<Integer> stk = new Stack<>();
        stk.push(1);
        stk.push(2);
        stk.push(3);
        System.out.println(stk);
    }
}
