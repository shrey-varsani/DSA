package com.shrey.dsa.arrays;
public class DNF {

    static void sort012(int[] arr) {
        int len = arr.length;

        // low, mid and high

        int mid = 0, low = 0, high = arr.length - 1;

        while(mid <= high) {
            if(arr[mid] == 0) {
                swap(arr, low, mid);
                mid++;
                low++;
            } else if(arr[mid] == 1) {
                mid++;
            } else {
                swap(arr, mid, high);
                high--;
            }
        }

        return;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return;
    }
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 0, 0, 1, 2, 2, 1, 0};
        // sort 012
        System.out.println("before sorting : ");
        printArr(arr);
        sort012(arr);

        System.out.println("after sorting : ");
        printArr(arr);
    }    


    static void printArr(int[] arr) {
        for(int ele: arr) {
            System.out.print(ele + " ");
        }

        System.out.println();

        return;
    }
}
