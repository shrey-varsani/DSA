package com.shrey.dsa.recursion;

import java.util.*;

public class NoConsec1s {
    public static int noConsecutive1s(int n) {
        // base case => n has to be 1 atleast

        // when n == 1
        int zeroAtEnd = 1, oneAtEnd = 1;
        int res = zeroAtEnd + oneAtEnd;

        if(n == 1) return res;

        int i = 2;
        while(i <= n) {
            // update zeroAtEnd and oneAtEnd

            /*
            To add 0 at the end take all prev strings
            To add 1 at the end take all prev strings which have 0 at the end 
             */

            oneAtEnd = zeroAtEnd;
            zeroAtEnd = res;
            // now do count for current case 
            res = oneAtEnd + zeroAtEnd;

            i++;
        }

        return res;
    }

    public static void generate(String curr, int n, List<String> res) {
        // valid => no consecutive 1's in the given/ current string
        if(curr.length() == n) {
            // add this valid string
            res.add(curr);
            return;
        }

        // always add '0' at the end
        generate(curr + "0", n, res);

        // add one if prev char is not 1
        if(curr.isEmpty() || curr.charAt(curr.length() - 1) != '1') {
            generate(curr + "1", n, res);
        }
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println(noConsecutive1s(n));

        List<String> res = new ArrayList<>();
        generate("", n, res);

        for(String str: res) {
            System.out.print(str + " ");
        }
    }
}
