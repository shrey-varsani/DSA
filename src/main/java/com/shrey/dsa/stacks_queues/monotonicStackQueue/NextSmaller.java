package com.shrey.dsa.stacks_queues.monotonicStackQueue;

import java.util.*;

public class NextSmaller {
    public int[] nextSmaller(int[] arr) {
        // [2, 1, 5, 6, 2, 3]
        int len = arr.length;

        int[] res = new int[len];

        Stack<Integer> stk = new Stack<>();

        for(int i=len-1; i>=0; i--) {
            int curr = i;

            while(!stk.isEmpty() && arr[stk.peek()] >= arr[curr]) {
                stk.pop();
            }

            if(stk.isEmpty()) {
                res[i] = len;
            } else {
                res[i] = stk.peek();
            }

            stk.push(curr);
        }

        return res;
    }

    public static int[] prevSmaller(int[] arr) {
        int len = arr.length;

        Stack<Integer> stk = new Stack<>();

        int[] res = new int[len];
        for(int i=0; i<len; i++) {
            int curr = i;
            while(!stk.isEmpty() && arr[stk.peek()] >= arr[curr]) {
                stk.pop();
            }

            res[i] = (stk.isEmpty()) ? -1 : stk.peek();
            stk.push(curr);
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 2, 3};
        // NextSmaller solution = new NextSmaller();
        // int[] smaller = solution.nextSmaller(arr);
        // int[] greater = new NextGreater().nextGreater(arr);
        // printArr(smaller);
        // printArr(greater);

        int[] greater2 = new NextGreater().nextrGreater2(arr);
        printArr(greater2);

        int[] a = {4,5,2,10,8};
        int[] prevSmaller = prevSmaller(a);
        printArr(prevSmaller);

   }

   public static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }
        System.out.println();
   }
}
