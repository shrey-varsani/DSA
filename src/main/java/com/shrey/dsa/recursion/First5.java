package com.shrey.dsa.recursion;

import java.util.Stack;

public class First5 {

    static final double MOD = 1e9 + 7;

    static int atoi(String str) {
        // manually handle all conditions 
        if(str == null || str.length() == 0) return 0;

        // remove leading spaces 
        int i=0;
        while(i < str.length() && str.charAt(i) == ' ') i++;
        if(i == str.length()) return 0;

        int sign = 1;
        if(str.charAt(i) == '+') {
            sign = 1;
            i++;
        } else if(str.charAt(i) =='-') {
            sign = -1;
            i++;
        }
        long res = 0;
        // character handling 
        // remove leading zeroes
        while(i < str.length() && str.charAt(i) == '0') i++;
        // use recursion now 
        return sign * atoiHelper(str, i, res, sign);
    }

    static int atoiHelper(String str, int currIdx, long res, int sign) {
        // recursion => check for current function/ current string
        if(currIdx >= str.length() || !Character.isDigit(str.charAt(currIdx))) {
            return sign * (int) res;
        }

        char curr = str.charAt(currIdx);
        res = (res * 10) + (curr - '0');

        if(res * sign <= Integer.MIN_VALUE) return Integer.MIN_VALUE;
        if(res * sign >= Integer.MAX_VALUE) return Integer.MAX_VALUE;

        return atoiHelper(str, currIdx + 1, res, sign);
    }

    static double myPow(double x, int n) {
        long exp = n;

        if(exp < 0) {
            return 1/ pow(x, -n);
        }

        return pow(x, exp);
    }

    static double pow(double x, long n) {
        if(n == 0) return 1.0;
        if(n == 1) return x;
        if(n % 2 == 0) {
            return pow(x * x, n / 2);
        }

        return x * pow(x, n - 1);
    }

    static void sortStack(Stack<Integer> stk) {
        if(stk.isEmpty()) {
            return;
        }

        int top = stk.pop();
        sortStack(stk);
        insertLesser(stk, top);
    }

    static void insertLesser(Stack<Integer> stk, int element) {
        if(stk.isEmpty() || stk.peek() >= element) {
            stk.push(element);
            return;
        }

        // recursion
        int top = stk.pop();
        insertLesser(stk, element);
        stk.push(top);
    }

    static void reverseStack(Stack<Integer> stk) {
        if(stk.isEmpty()) return;
        int x = stk.pop();
        reverseStack(stk);
        
        // after returning to prev call now add poped element at last/ bottom in stack
        insertAtBottom(stk, x);
    }

    static void insertAtBottom(Stack<Integer> stk, int element) {
        if(stk.size() == 0) {
            // add element
            stk.push(element);
            return;
        }
        int top = stk.pop();
        insertAtBottom(stk, element);
        // add prev poped element back in stack
        stk.push(top);
    }

    // static int countGoodNums(int currIdx, int n) {
    //     if(currIdx == n) return 1;

    //     int res = 0;
    //     if(currIdx % 2 == 0) {
    //         for(int digit: {})
    //         res = (int) ((res + countGoodNums(currIdx + 1, n)) % MOD);
    //     } else {
    //         res = (int) ((res + countGoodNums(currIdx + 1, n)) % MOD);
    //     }
    // }
    public static void main(String[] args) {
        Stack<Integer> stk = new Stack<>();
        stk.push(1);
        stk.push(5);
        stk.push(2);
        stk.push(4);
        stk.push(3);

        System.out.println(stk);
        //reverseStack(stk);
        //System.out.println(stk);

        sortStack(stk);
        // 1 at top and 5 at bottom
        System.out.println(stk);
    }
}
