package com.shrey.dsa.arrays;

import java.util.HashMap;

public class Hard4 {

    static int noOfInversions(int[] arr) {
        int len = arr.length;
        return mergeSort(arr, 0, len - 1);
    }

    static int maxSubArrWith0Sum(int[] arr) {
        int len = arr.length;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<len; i++) {
            int sum = 0;
            for(int j=i; j<len; j++) {
                sum += arr[j];

                if(sum == 0) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }

        return max;
    }

    static int countNoInversionsBrute(int[] arr) {
        int count = 0;

        for(int i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; j++) {
                if(arr[i] > arr[j]) {
                    count++;
                }
            }
        }

        return count;
    }

    static int noOfSubArrWithXORKOpt(int[] arr, int k) {
        int len = arr.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);
        int xor = 0, count = 0;

        for(int i=0; i<len; i++) {
            xor ^= arr[i];

            int need = xor ^ k;     // need is for x
            if(map.containsKey(need)) {
                count += map.get(need);     // if need has multiple values ( counts ) in map
            }

            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        return count;
    }

    static int noOfSubArrWithXORK2(int[] arr, int k) {
        int len = arr.length;
        int count = 0;

        for(int i=0; i<len; i++) {
            int xor = 0;
            for(int j=i; j<len; j++) {
                
                xor ^= arr[j];

                if(xor == k) {
                    count++;
                }
            }
        }

        return count;
    }

    static int noOfSubArrWithXORK1(int[] arr, int k) {
        int len = arr.length;
        int count = 0;

        for(int i=0; i<len; i++) {
            for(int j=i; j<len; j++) {
                int xor = 0;

                for(int l=i; l<=j; l++) {
                    xor ^= arr[l];
                }

                if(xor == k) {
                    count++;
                }
            }
        }

        return count;
    }
    public static void main(String[] args) {
        int[] arr = {5, 6, 4, 3, 1, 2};
        // System.out.println(noOfSubArrWithXORK1(arr, 6));
        // System.out.println(noOfSubArrWithXORK2(arr, 6));
        // System.out.println(noOfSubArrWithXORKOpt(arr, 6));

        int[] inversions = {5, 3, 2, 4, 1};
        // System.out.println(countNoInversionsBrute(inversions));
        // System.out.println(countNoInversionsOpt(inversions));

        int[] array = {9, -3, 3, -1, 6, -5};
        //System.out.println(maxSubArrWith0Sum(array));

        int count = noOfInversions(inversions);
        System.out.println(count);

    }

    static int mergeSort(int[] arr, int start, int end) {
        int count = 0;
        if(start >= end) return count;

        int mid = start + ( end - start ) / 2;

        count += mergeSort(arr, start, mid);        // at every left hand side tree  ->  where we return the count before original merge
        count += mergeSort(arr, mid+1, end);        // at every right hand side tree ->  where we return the count before original merge

        count += merge(arr, start, mid, end);
        return count;
    }

    static int merge(int[] arr, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int idx = 0;
        int count = 0;

        int left = start, right = mid + 1;
        while(left <= mid && right <= end) {
            if(arr[left] <= arr[right]) {
                temp[idx++] = arr[left++];
            } else {        // matches the condition
                // arr[right] > arr[left]       => arr[i] > arr[j]
                count += (mid - left + 1);  // [2,3,8,9]    [1,2,3,5]
                                        //    left    mid  (mid+1) right
                                        // left is moving which is start 
                // don't do mid - start + 1 => as start is fixed which can give 
                // wrong answer, also comparison is based on left not start
                temp[idx++] = arr[right++];
            }
        }

        while(left <= mid) temp[idx++] = arr[left++];
        while(right <= end) temp[idx++] = arr[right++];

        idx = 0;
        while(idx < temp.length) {
            arr[start + idx] = temp[idx++];
        }

        return count;
    }

}
