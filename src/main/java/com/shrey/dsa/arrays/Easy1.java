package com.shrey.dsa.arrays;

public class Easy1 {

    static int getMax(int[] arr) {
        int max = Integer.MIN_VALUE;

        for(int ele: arr) {
            if(ele > max) {
                max = ele;
            }
        }

        return max;
    }

    static int getSecondMax(int[] arr) {
        int max = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;

        for(int ele: arr) {
            if(ele > max) {
                secondMax = max;
                max = ele;
            } else if(ele < max && ele > secondMax) {
                secondMax = ele;
            }
        }

        return secondMax;

    }

    static int getMin(int[] arr) {
        int min = Integer.MAX_VALUE;

        for(int ele: arr) {
            if(ele < min) {
                min = ele;
            }
        }

        return min;
    }

    static boolean isSorted(int[] arr) {
        int start = 0, end = arr.length - 1;

        while(start < end) {
            if(arr[start] > arr[end]) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    static void removeDuplicates(int[] arr) {       // 1 2 2 1 1 2 1 2 2
        int i = 0;

        for(int j=1; j<arr.length; j++) {
            if(arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }

        for(int k=0; k<=i; k++) {
            System.out.print(arr[k] + " ");
        }

        System.out.println();
        return;
    }

    static void move0sAtEnd(int[] arr) {
      int idx = 0;
      int count = 0;

      for(int ele: arr) {
        if(ele != 0) {
            // non zero element
            arr[idx++] = ele;
        }
      }

      while(idx < arr.length) {
        arr[idx] = 0;
        idx++;
      }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 1, 1, 2};
        //System.out.println(isSorted(arr));

        removeDuplicates(arr);
        printArr(arr);

        // int[] arr2 = {0, 0, 1, 2, 3, 0, 4, 0, 1, 2};
        // move0sAtEnd(arr2);
        // printArr(arr2);

    }

    static void printArr(int[] arr) {
        for(int ele: arr) {
            System.out.print(ele + " ");
        }

        System.out.println();
    }
    
}


