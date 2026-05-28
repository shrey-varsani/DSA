package com.shrey.dsa.recursion;

import java.util.*;

public class GenerateParenthesis {
    static void generate(String curr, int open, int close, List<String> res, int n) {
        if(curr.length() == 2 * n) {
            res.add(curr.toString());
            return;
        } 
        if(open != 0) {
            StringBuilder temp = new StringBuilder(curr);
            temp.append("(");
            generate(temp.toString(), open - 1, close, res, n);
        }

        // if open curr open > close => Invalid   => "(()))"  => open = 1 and close = 0
        if(close > open) {
            StringBuilder temp = new StringBuilder(curr);
            temp.append(")");
            generate(temp.toString(), open, close - 1, res, n);
        }
    }

    public static void main(String[] args) {
        int n = 3;
        List<String> res = new ArrayList<>();
        generate("", n, n, res, n);

        for(String str: res) {
            System.out.println("\"" + str + "\"");
        }
    }
}
