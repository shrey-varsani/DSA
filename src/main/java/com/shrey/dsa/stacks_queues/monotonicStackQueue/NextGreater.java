package com.shrey.dsa.stacks_queues.monotonicStackQueue;

import java.util.*;

public class NextGreater {
    public int[] nextGreater(int[] arr) {
        // [2, 1, 5, 6, 2, 3]
        Stack<Integer> stk = new Stack<>();
        int[] res = new int[arr.length];

        for(int i=arr.length-1; i>=0; i--) {
            int curr = arr[i];

            while(!stk.isEmpty() && curr >= stk.peek()) {       // next greater only
                stk.pop();
            }

            // if stk is empty => no next greater for curr => put -1 in res and put curr in stk
            if(stk.isEmpty()) {
                res[i] = -1;
            } else {
                // got next greater => put in res and push curr in stack
                res[i] = stk.peek();
            }

            stk.push(curr);
        }

        return res;
    }

    public int[] nextrGreater2 (int[] arr) {
        int len = arr.length;
        int[] res = new int[len];

        Stack<Integer> stk = new Stack<>();

        // given arr is circular
        for(int i=2*arr.length-1; i>=0; i--) {
            int currIdx = (i % len);

            while(!stk.isEmpty() && arr[stk.peek()] <= arr[currIdx]) {
                stk.pop();
            }

            if(i < len) {
                res[i] = (stk.isEmpty()) ? -1 : arr[stk.peek()];
            }

            stk.push(currIdx);
        }

        return res;
    }

    public int[] countNoOfGreater(int[] arr) {
        int[] res = new int[arr.length];
        for(int i=0; i<arr.length; i++) {
            int cnt = 0;
            for(int j=i+1; j<arr.length; j++) {
                if(arr[j] > arr[i]) cnt++;
            }

            res[i] = cnt;
        }

        return res;
    }

    class Pair {
        int val, idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public int[] countNoOfGreaterMergeSort(int[] nums) {
        int len = nums.length;
        int[] res = new int[len];
        Pair[] arr = new Pair[len];

        for(int i=0; i<nums.length; i++) {
            arr[i] = new Pair(nums[i], i);
        }

        mergeSort(arr, 0, len - 1, res);
        return res;
    }

    public void mergeSort(Pair[] arr, int start, int end, int[] res) {
        if(start >= end) return;

        int mid = start + ( end - start ) / 2;

        mergeSort(arr, start, mid, res);
        mergeSort(arr, mid + 1, end, res);
        merge(arr, start, mid, end, res);
    }

    public void merge(Pair[] arr, int start, int mid, int end, int[] res) {
        Pair[] temp = new Pair[end - start + 1];
        int k = 0;
        int i = start, j = mid + 1;
        while(i <= mid && j <= end) {
            if(arr[i].val < arr[j].val) {
                res[arr[i].idx] += (end - j + 1);
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid) temp[k++] = arr[i++];
        while(j <= end) temp[k++] = arr[j++];

        // push back
        for(int l=0; l<temp.length; l++) {
            arr[l + start] = temp[l];
        }
    }

    public static int[] prevGreater(int[] arr) {
        int len = arr.length;
        int[] res = new int[len];

        Stack<Integer> stk = new Stack<>();
        for(int i=0; i<len; i++) {
            int curr = i;
            while(!stk.isEmpty() && arr[stk.peek()] <= arr[i]) {
                stk.pop();
            }

            res[i] = (stk.isEmpty()) ? -1 : arr[stk.peek()];

            stk.push(curr);
        }

        return res;
    }
}
