package com.shrey.dsa.binary_search;

public class Easy1 {
    static int[] floorAndCeil(int[] arr, int x) {
        int len = arr.length;

        int floor = -1, ceil = len;
        int start = 0, end = len - 1;

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] == x) {
                floor = arr[mid];
                ceil = arr[mid];
                break;
            } else if(arr[mid] <= x) {
                // floor 
                floor = arr[mid];
                start = mid + 1;
            } else {
                // ceil
                ceil = arr[mid];
                end = mid - 1;
            }
        }

        return new int[]{floor, ceil};
    }

    static int floorVal(int[] arr, int x) {     // largest val <= x
        int len = arr.length;

        int ans = -1;
        int start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] <= x) {
                ans = arr[mid];
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return ans;
    }

    static int ceilVal(int[] arr, int x) {      // smallest val >= x
        int len = arr.length;

        int ans = len, start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] >= x) {
                ans = arr[mid];
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    static int searchInsertPosition(int[] arr, int n) {
        int len = arr.length;       // just search for the next greater element of n
                                // since it may be repeatative or already present in arr
                                // implement lower bound 

        int start = 0, end = len - 1;
        int ans = len;

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] >= n) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    static int getLowerBound(int[] arr, int n) {
        int len = arr.length;

        int start = 0, end = len - 1;
        int ans = len;  // hypothetical index if the result has no index

        while(start <= end) {
            int mid = start + ( end - start ) / 2;
            if(arr[mid] >= n) {         // satisfies the lower bound condition
                // possible answer but move left and remove right
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    static int getUpperBound(int[] arr, int n) {
        int ans = arr.length;

        int len = arr.length;
        int start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] > n) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        // int[] arr = {1, 2, 3, 3, 7, 8, 9, 9, 9, 11};
        // int n = 9;     
        
        // System.out.println(getLowerBound(arr, n));
        // System.out.println(getUpperBound(arr, n));

        // int[] insert = {1, 2, 2, 4, 7};
        // int m = 2;
        // System.out.println(searchInsertPosition(insert, m));

        int[] fc = {10, 20, 30, 40};
        int x = 25;
        System.out.println(floorVal(fc, x));
        System.out.println(ceilVal(fc, x));

        int[] res = floorAndCeil(fc, x);
        printArr(res);
    }

    static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}
