package com.shrey.dsa.binary_search;

public class Easy2 {

    // solve the problem => single element in sorted array
    // [1,1,2,3,3,4,4,8,8]

    static int timesArrIsSorted(int[] arr) {
        // find the index of min 
        int len = arr.length;
        int start = 0, end = len - 1;
        int min = Integer.MAX_VALUE;
        int idx = -1;

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[start] <= arr[mid] && arr[mid] <= arr[end]) {
                min = Math.min(min, arr[start]);
                idx = start;
                break;
            }

            if(arr[start] <= arr[mid]) {
                min = Math.min(min, arr[start]);
                idx = start;
                start = mid + 1;
            } else {
                min = Math.min(min, arr[mid]);
                idx = mid;
                end = mid - 1;
            }
        }

        return idx;
    }

    static int getMinInRotatedSorted2(int[] arr) {
        int len = arr.length;
        int start = 0, end = len - 1;
        int min = Integer.MAX_VALUE;

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[start] <= arr[mid] && arr[mid] <= arr[end]) {
                min = Math.min(min, arr[start]);
                break;
            }

            if(arr[start] <= arr[mid]) {
                min = Math.min(min, arr[start]);
                start = mid + 1;
            } else {
                min = Math.min(min, arr[mid]);
                end = mid - 1;
            }
        }

        return min;
    }

    static int getMinInRotatedSorted(int[] arr) {
        int len = arr.length;

        int start = 0, end = len - 1;
        int min = Integer.MAX_VALUE;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            // pick first elements in both sorted halves
            if(arr[start] <= arr[mid]) {
                min = Math.min(min, arr[start]);
                start = mid + 1;
            } else {
                min = Math.min(min, arr[mid]);
                end = mid - 1;
            }
        }

        return min;
    }

    static boolean searchInRotatedRepeating(int[] arr, int target) {
        int len = arr.length;
        int start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] == target) {
                return true;
            }

            if(arr[start] == arr[mid] && arr[mid] == arr[end]) {
                start++;
                end--;

                // just skip this case
                continue;
            } else if(arr[start] <= arr[mid]) {
                if(arr[start] <= target && target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if(arr[mid] < target && target <= arr[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return false;
    }

    static int searchInRotated(int[] arr, int target) {
        int len = arr.length;

        int start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] == target) return mid;

            else if(arr[start] <= arr[mid]) {
                if(arr[start] <= target && target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if(arr[mid] <= arr[end]) {
                    if(arr[mid] < target && target <= arr[end]) {
                        start = mid + 1;
                    } else {
                        end = mid - 1;
                    }
                }
            }
        }

        return -1;      // not founded
    }

    static int noOfTimesElementOccur(int[] arr, int x) {

        int first = getFirstOccur(arr, x);
        int last = getLastOccur(arr, x);

        if(first == -1) {
            System.out.print(x + " is not even present in array! Take your ");
            return -1;
        }

        return last - first + 1;
    }

    static int getFirstOccur(int[] arr, int x) {
        int len = arr.length;

        int ans = -1, start = 0, end = len - 1;
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] == x) {
                ans = mid;
                end = mid - 1;
            } else if(arr[mid] < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        // if(ans == -1) {
        //     System.out.print(x + " is not even present! Take your ");
        // }
        
        return ans;
    }

    static int getLastOccur(int[] arr, int x) {
        int len = arr.length;
        int start = 0, end = len - 1;
        int ans = -1;

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(arr[mid] == x) {
                ans = mid;
                start = mid + 1;
            } else if(arr[mid] < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        // if(ans == -1) {
        //     System.out.print(x + " is not even present! Take your ");
        // }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {3,4,4,13,13,13,20,40};
        // System.out.println(getFirstOccur(arr, 100));
        // System.out.println(getLastOccur(arr, 100));

        //System.out.println(noOfTimesElementOccur(arr, 400));

        int[] arr2 = {4,5,6,7,0,1,2,3};
        int k = 3;
        //System.out.println(searchInRotated(arr2, k));

        int[] arr3 = {7, 8, 1, 2, 3, 3, 3, 4, 5, 6};
        int l = 2;
        //System.out.println(searchInRotatedRepeating(arr3, l));
        System.out.println(getMinInRotatedSorted2(arr2));
        System.out.println(timesArrIsSorted(arr2));

    }
}