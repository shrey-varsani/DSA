package com.shrey.dsa.arrays;

public class Hard5 {
    static int reversePairs(int[] arr) {
        int len = arr.length;

        return mergeSort(arr, 0, len - 1);
    }

    static int mergeSort(int[] arr, int start, int end) {
        int count = 0;
        if(start >= end) return count;

        int mid = start + ( end - start ) / 2;

        count += mergeSort(arr, start, mid);
        count += mergeSort(arr, mid + 1, end);
        count += countPairs(arr, start, mid, end);

        merge(arr, start, mid, end);
        return count;
    }

    static int countPairs(int[] arr, int start, int mid, int end) {
        int right = mid + 1;
        int count = 0;

        for(int i=start; i<=mid; i++) {  // count for every elemennt on the left
            // match the condition on the right
            while(right <= end && arr[i] > 2 * arr[right]) {
                right++;
                // just do right++ nothing else
            }

            // count for every element on the left 
            count += (right - (mid + 1));
        }

        return count;
    }

    static void merge(int[] arr, int start, int mid, int end) {
        int left = start, right = mid + 1;
        int idx = 0;
        int[] temp = new int[end - start + 1];
        while(left <= start && right <= end) {
            if(arr[left] <= arr[right]) {
                temp[idx++] = arr[left++];
            } else {
                temp[idx++] = arr[right++];
            }
        }

        while(left <= mid) temp[idx++] = arr[left++];
        while(right <= end) temp[idx++] = arr[right++];

        idx = 0;
        while(idx < temp.length) {
            arr[start + idx] = temp[idx++];
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 3, 1};
        int cnt = reversePairs(arr);
        System.out.println(cnt);
    }
}
