package com.shrey.dsa.binary_search;

public class Medium2 {

    static int countStudents(int[] arr, int pages) {
        int currStudents = 1;
        int currPages = 0;      // distributed pages to curr Student
        for(int i=0; i<arr.length; i++) {
            if(arr[i] + currPages > pages) {
                currStudents++;
                currPages = arr[i];
            } else {
                currPages += arr[i];
            }
        }

        return currStudents;
    }

    static int bookAllocation(int[] pages, int students) {
        int books = pages.length;

        if(books < students) return -1;     // distribution is not possible
        int start = getMax(pages), end = getSum(pages);

        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            if(countStudents(pages, mid) > students) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return start;
    }

    static int bookAllocationBrute(int[] pages, int students) {
        int books = pages.length;

        if(books < students) return -1;     // no possible distribution

        // range => (max(pages), sum(pages))
        for(int i=getMax(pages); i<getSum(pages); i++) {
            if(countStudents(pages, i) <= students) {
                return i;
            }
        }

        return -1;
    }

    static int daytoShip(int[] arr, int capacity) {     // 
        int currDays = 1;
        int load = 0;
        for(int i=0; i<arr.length; i++) {
            if(load + arr[i] > capacity) {      // overload
                currDays++;             // add load to new day
                load = arr[i];
            } else {            // just add the load
                load += arr[i];
            }
        }

        return currDays;        // no of days for capacity
    }

    static int capactiyToShipProducts(int[] arr, int days) {
        // range => (min, sum)
        int min = getMin(arr);
        int sum = getSum(arr);
        for(int i=min; i<=sum; i++) {           // i => capacity
            if(daytoShip(arr, i) <= days) return i;     // enough to ship products
        }

        return -1;
    }

    static int smallestDivisorThresholdBrute(int[] arr, int limit) {
        int sum = 0;
        for(int i=1; i<getMax(arr); i++) {
            sum += Math.ceil((double) arr[i]/ (double)i);

            if(sum <= limit) {
                return i;
            }
        }

        return -1;
    }

    static int getSumByDivisor(int[] arr, int div) {
        int sum = 0;
        for(int i=0; i<arr.length; i++) {
            sum += (int) Math.ceil((double)(arr[i])/ (double) div);
        }

        return sum;
    }

    static int smallestDivisorThreshold(int[] arr, int limit) {
        int len = arr.length;
        if(limit < len) {
            return - 1;
        }

        int start = 1, end = getMax(arr);
        while(start <= end) {
            int mid = start + ( end - start ) / 2;

            int currSum = getSumByDivisor(arr, mid);
            if(currSum <= limit) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return start;
    }
    public static void main(String[] args) {
        int[] arr = {25, 46, 28, 49, 24};
        int students = 4;
        System.out.println(bookAllocation(arr, students));
        int threshold = 5;
        //System.out.println(getSumByDivisor(arr, threshold));
    }

    static int getSum(int[] arr) {
        int sum = 0;
        for(int i: arr) {
            sum += i;
        }
        return sum;
    }

    static int getMin(int[] arr) {
        int min = Integer.MAX_VALUE;
        for(int i: arr) {
            min = Math.min(min, i);
        }

        return min;
    }

    static int getMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i: arr) {
            if(i > max) {
                max = i;
            }
        }

        return max;
    }
}
