package com.shrey.dsa.greedy;

import java.util.Arrays;

public class Easy2 {

    static boolean lemonadeChange(int[] bills) {       
        // take 5 dollars and then give the remaining amount
        // if(bills[i] == 10) {
        //  take 10 and give 5 
        // }
        int len = bills.length;

        int five = 0, ten = 0;
        for(int i=0; i<len; i++) {
            if(bills[i] == 5) {
                five++;
            } else if(bills[i] == 10) {
                ten++;

                if(five > 0) {
                    five--;
                } else {
                    return false;
                }
            } else {        // twenty => take 20 and give 15        from 3 times 5 dollars or 1 ten dollar and 1 five dollar
                if(five > 0 && ten > 0) {  
                    five--;
                    ten--;
                } else if(five >= 3){
                    five -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }

    static int shortestJobFirst(int[] bt) {
        int len = bt.length;
        Arrays.sort(bt);

        int wt = 0, exTime = 0;
        for(int i=0; i<len; i++) {
            wt += exTime;
            exTime += bt[i];
        }

        return (int) (wt/len);
    }
    public static void main(String[] args) {
        int[] bills = {5, 5, 5, 10, 20};
        //System.out.println(lemonadeChange(bills));

        int[] bt = {3, 1, 8, 5};
        System.out.println(shortestJobFirst(bt));
    }
}
