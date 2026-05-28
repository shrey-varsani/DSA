package com.shrey.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class Hard3 {

    // alternatives in array

    static int[] rearrangeAlternativesOpt(int[] arr) {
        int len = arr.length;

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        int[] res = new int[len];

        for(int i=0; i<len; i++) {
            if(arr[i] > 0) pos.add(arr[i]);
            else neg.add(arr[i]);  
        }

        // if any list is bigger than other
        if(pos.size() < neg.size()) {
            for(int i=0; i<pos.size(); i++) {       // first go for lesser size
                res[2*i] = pos.get(i);
                res[2*i+1] = neg.get(i);
            }

            // remaining negative elements
            int idx = pos.size() * 2;
            for(int i=pos.size(); i<neg.size(); i++) {
                res[idx++] = neg.get(i);
            }
        } else {
                for(int i=0; i<neg.size(); i++) {   // first go for lesser size
                    res[2*i] = pos.get(i);
                    res[2*i+1] = neg.get(i);
                }
    
                // remaining negative elements
                int idx = neg.size() * 2;
                for(int i=neg.size(); i<pos.size(); i++) {
                    res[idx++] = pos.get(i);
                }
        }

        return res;
    }

    static int[] rearrangeAlternativesBetter(int[] arr) {
        int[] res = new int[arr.length];
        int posIdx = 0, negIdx = 1;
        // pos => pos += 2
        // neg => neg += 2

        for(int i=0; i<arr.length; i++) {       // O(N)     Just One Pass
            if(arr[i] > 0) {
                res[posIdx] = arr[i];
                posIdx += 2;
            } else {
                res[negIdx] = arr[i];
                negIdx += 2;
            }
        }


        return res;
    }
    static void rearrangeAlternativesBrute(int[] arr) {
        // N => arr.length
        int[] pos = new int[arr.length / 2];
        int[] neg = new int[arr.length / 2];

        // pos => put pos numbers
        // neg => put neg numbers
        int Posidx = 0, Negidx = 0;
        for(int i=0; i<arr.length; i++) {       // O(N)
            if(arr[i] > 0) {
                pos[Posidx++] = arr[i];
            } else {
                neg[Negidx++] = arr[i];
            }
        }

        // int k = 0, i = 0, j = 0;
        // while(i < Posidx && j < Negidx) {       // O(N)
        //     arr[k++] = pos[i++];
        //     arr[k++] = neg[j++];
        // }

        for(int l=0; l<arr.length/2; l++) {         // O(N / 2)
            arr[l*2] = pos[l];
            arr[l*2+1] = neg[l];
        }

        return;

        // TC => O(N) + O(N/2)
        // SC => O(N)
    }

    // merge two sorted arrays
    static void mergeTwoSortedArrOpt2(int[] A, int n, int[] B, int m) {

        // Using shell sort
        int len = n + m;
        int gap = (len / 2) + (len % 2);

        while(gap > 0) {
            int first = 0;
            int second = first + gap;

            while(second < len) {
                // regular
                if(first < n && second >= n) {
                    swapIfGreater(A, B, first, second - n);     // to keep valid indices of array
                } else if(first >= n) {  // second < len => both in the second array
                    swapIfGreater(B, B, first - n, second - n);
                } else {   // second < n     // both in the first array
                    swapIfGreater(A, A, first, second);
                }

                first++;
                second++;
            }

            if(gap == 1) {
                break;
            }

            gap = (gap / 2) + (gap % 2);
        }
        
    }

    static void mergeTwoSortedArrOpt1(int[] A, int n, int[] B, int m) {
        int first = n-1, second = 0;

        while(first >= 0 && second < m) {
            if(A[first] > B[second]) {
                // swap method will not change/swap the elements of arrays
                
                // swap elements
                int temp = A[first];
                A[first] = B[second];
                B[second] = temp;

                // or implement method with passing both arrays and indices => first 
                                                                        // and second

                first--;
                second++;
            } else {
                // all remaining elements in both ( prev of first and after of second ) ways will be sorted
                break;
            }
        }

        // sort both arrays
        Arrays.sort(A);
        Arrays.sort(B);
    }
    static void mergeTwoSortedArrBrute(int[] A, int n, int[] B, int m) {
        // using extra space
        int[] C = new int[n + m];

        int idx = 0;
        int i=0, j=0;

        while(i < n && j < m) {
            if(A[i] <= B[j]) {
                C[idx++] = A[i++];
            } else {
                C[idx++] = B[j++];
            }
        }

        // one of index remains
        while(i < n) {
            C[idx++] = A[i++];
        }

        while(j < m) {
            C[idx++] = B[j++];
        }

        // push back in sorted manner
        for(int l=0; l<n; l++) {
            A[l] = C[l];
        }

        for(int l=0; l<m; l++) {
            B[l] = C[l + n];
        }
    }
    public static void main(String[] args) {
        // int n = 4;
        // int m = 3;
        // int[] A = {1, 4, 8 , 10};
        // int[] B = {2, 3, 9};

        // printArr(A);
        // printArr(B);

        // mergeTwoSortedArrBrute(A, n, B, m);
        // printArr(A);
        // printArr(B);

        // mergeTwoSortedArrOpt2(A, n, B, m);
        // printArr(A);
        // printArr(B);

        // mergeTwoSortedArrOpt1(A, n, B, m);
        // printArr(A);
        // printArr(B);

        int[] arr = {3, 2, -3, 1, -5, -2};
        printArr(arr);

        int[] ans = rearrangeAlternativesOpt(arr);
        printArr(ans);

    }

    static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

    static void swapIfGreater(int[] A, int[] B, int first, int second) {
 
        if(A[first] > B[second]) {
            int temp = A[first];
            A[first] = B[second];
            B[second] = temp;

        }
        return;
    }
}
