package com.shrey.dsa.arrays;

import java.util.*;

public class Easy2 {

    static void rotateLeftBy1(int[] arr) {
        int first = arr[0];
        int idx = 0;

        for(int i=1; i<arr.length; i++) {
            arr[idx++] = arr[i]; 
        }

        arr[idx] = first;
        return;
    }

    // static void rotateLeftByN(int[] arr, int N) {       // 1 2 3 4 5 6 7      N = 3

    //     N = N % arr.length;

    //     int[] temp = new int[N];
    //     int idx = 0;

    //     for(int i=0; i<N; i++) {        // temp = {1 2 3}
    //         temp[i] = arr[i];
    //     }

    //     for(int i=N; i<arr.length; i++) {       // 4 5 6 7    and temp = {1 2 3}
    //         arr[i - N] = arr[i];
    //     }

    //     int j = 0;
    //     for(int i=arr.length-N; i<arr.length; i++) {            //   i=7-3 => i = 4 & arr[i] = 5
    //         arr[i] = temp[j];
    //         j++;
    //     }

    //     return;

    //     // now do this for leetcode concept      ans => {5, 6, 7, 1, 2, 3, 4}
    // }

    static void rotateByN(int[] arr, int N) {
        // left rotation
        // 1 2 3 4 5 6 7 & N = 3 => output => 4 5 6 7 1 2 3
        int[] temp = new int[N];
        for(int i=0; i<N; i++) temp[i] = arr[i];

        int idx = 0;
        for(int i=N; i<arr.length; i++) {
            arr[idx++] = arr[i];
        }

        for(int i=0; i<arr.length; i++) {
            arr[arr.length - N + i] = temp[i];
        }
    }

    static int[] unionOf2SortedArrays(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;

        Set<Integer> set = new HashSet<>();
        for(int num1: arr1) {
            set.add(num1);
        } 
        
        for(int num2: arr2) {
            set.add(num2);
        }

        int[] result = new int[set.size()];
        int i=0;
        for(int ele: set) {
            result[i++] = ele;
        }

        return result;
    }

    static int[] unionOf2SortedArraysOpt(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;

        List<Integer> ans = new ArrayList<>();

        int i=0, j=0;

        while(i < len1 && j < len2) {
            if(arr1[i] == arr2[j]) {
                if(ans.isEmpty() || ans.get(ans.size() - 1) != arr1[i]) {
                    ans.add(arr1[i]);
                }

                i++;
                j++;
            }

            else if(arr1[i] <= arr2[j]) {
                if(ans.isEmpty() || ans.get(ans.size() - 1) != arr1[i]) {
                    ans.add(arr1[i]);
                }

                i++;
            }

            else {
                if(ans.isEmpty() || ans.get(ans.size() - 1) != arr2[j]) {
                    ans.add(arr2[j]);
                }

                j++;
            }
        }

         // if any pointers is still less than the length
         while(i < len1) {
            if(ans.isEmpty() || ans.get(ans.size() - 1) != arr1[i]) {
                ans.add(arr1[i]);
            }

            i++;
         }

         while(j < len2) {
            if(ans.isEmpty() || ans.get(ans.size() - 1) != arr2[j]) {
                ans.add(arr2[j]);
            }

            j++;
        }

        int[] arr = new int[ans.size()];
        int idx = 0;
        for(int ele: ans) {
            arr[idx++] = ele;
        }

        return arr;
    }

    static int[] intersactionOf2SortedArrays(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;

        Set<Integer> res = new HashSet<>();

        for(int ele: arr1) {
            res.add(ele);
        }

        for(int ele: arr2) {
            if(res.contains(ele)) {
                res.add(ele);
            }
        }

        int[] ans = new int[res.size()];
        int idx = 0;
        for(int ele: res) {
            ans[idx++] = ele;
        }

        return ans;
    }

    static int[] intersactionOf2SortedArraysOpt(int[] arr1, int[] arr2) {
        int len1 = arr1.length;
        int len2 = arr2.length;

        List<Integer> ans = new ArrayList<>();

        int i=0, j=0;

        while(i < len1 && j < len2) {
            if(arr1[i] < arr2[j]) {
                i++;
            }

            else if(arr2[j] < arr1[i]) {
                j++;
            }

            else {
                ans.add(arr1[i]);           // can be arr2[j] too
                i++;
                j++;
            }
        }

        int idx = 0;
        int[] res = new int[ans.size()];
        for(int ele: ans) {
            res[idx++] = ele;
        }

        return res;
    }
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 3, 3, 4, 5};
        int[] arr2 = {1, 2, 4, 4, 4, 5, 5, 6, 6, 6};

        // int[] ans = unionOf2SortedArraysOpt(arr1, arr2);
        // printArr(ans);

        // int[] res = intersactionOf2SortedArrays(arr1, arr2);
        // printArr(res);

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int N = 3;
        rotateByN(arr, N);
        printArr(arr);
        
    }

    static void printArr(int[] arr) {
        for(int ele: arr) {
            System.out.print(ele + " ");
        }

        System.out.println();
    }

    static void reverseArr(int[] arr, int start, int end) {
        int actualEnd = end - 1;
        while(start < actualEnd) {
            swap(arr, start, actualEnd);
            start++;
            actualEnd--;
        }

        return;
    }

    static void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
        return;
    }
}
