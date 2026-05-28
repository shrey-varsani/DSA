package com.shrey.dsa.greedy;

import java.util.*;

class Item {
    int val;
    int weight;

    public Item(int v, int w) {
        this.val = v;
        this.weight = w;
    }
}
class itemComparator implements Comparator<Item> {

    @Override
    public int compare(Item o1, Item o2) {
        double res1 = (double) (o1.val)/ (double) (o1.weight);
        double res2 = (double) (o2.val)/ (double) (o2.weight);
        return Double.compare(res2, res1);
    }
    
}

public class Easy1 {
    static double franctionalKnapsack(Item[] arr, int weightLimit) {
        Arrays.sort(arr, new itemComparator());

        int currWeight = 0;
        double currVal = 0.0;

        for(int i=0; i<arr.length; i++) {
            if(currWeight + arr[i].weight <= weightLimit) {
                currVal += arr[i].val;
                currWeight += arr[i].weight;
            } else {
                /*
                 needed weight 10 => we have weight 50 for val 100
                */

                // 10 * 100 / 50
                int remain = weightLimit - currWeight;
                currVal += ((double) arr[i].val * (double) remain)/ arr[i].weight;
                break;
            }
        }

        return currVal;
    }

    static int minNumberOfCoinsForCoinChange(int[] curr, int val) {
        ArrayList<Integer> list = new ArrayList<>();
        int V = val;
        int vals = curr.length;

        for(int i=vals-1; i>=0; i--) {
            while(V >= curr[i]) {
                V -= curr[i];
                list.add(curr[i]);
            }
        }

        return list.size();
    }

    static int assignCookies(int[] greed, int[] cookies) {
        // It's not necessary that every child must get the cookie.
        int children = greed.length;        // n
        int totalCookies = cookies.length;  // m

        Arrays.sort(greed);     // nLogn
        Arrays.sort(cookies);   // mLogm

        int left = 0, right = 0;        // left => cookies and right => greed

        while(left < totalCookies) {    // at least we have to try to give the cookie
            if(cookies[left] >= greed[right]) {     
                // if child gets more cookies than greed
                right++;
            }
            left++;
        }       // m
        return right;

        // TC => O(nlogn + mLogm + m) 
        // SC => O(1)
    }
    public static void main(String[] args) {
        // int[] greed = {1, 2, 3};
        // int[] size = {1, 1};

        // System.out.println(assignCookies(greed, size));

        // int[] arr = {-2, 1, -3, 4, -1, 2, 1};
        // System.out.println(maxSumOfSubArr(arr));

        Item[] arr = {
            new Item(500, 30), 
            new Item(400, 20), 
            new Item(200, 10)
        };
        int W = 40;
        //System.out.println(franctionalKnapsack(arr, W));
        //System.out.printf("%.2f", franctionalKnapsack(arr, W));

        int[] curr = {1, 2, 5, 10, 20, 50, 100, 500, 1000};
        int V = 2000;
        System.out.println(minNumberOfCoinsForCoinChange(curr, V));
    }

    static int maxSumOfSubArr(int[] arr) {
        int len = arr.length;
        int start = 0, end = 0, tempStart = 0;

        int sum = 0, max = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++) {
            sum += arr[i];

            if(sum > max) {
                max = sum;
                start = tempStart;
                end = i;
            }
            if(sum < 0) {
                sum = 0;
                tempStart = i + 1; 
            }
        }

        for(int i=start; i<=end; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        return max;
    }
}
