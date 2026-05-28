package com.shrey.dsa.stacks_queues.monotonicStackQueue;

import java.util.Stack;

public class RemoveKDigits {
    public String removeKdigits(String nums, int k) {
       Stack<Character> stk = new Stack<>();

       for(char ch: nums.toCharArray()) {
           while(!stk.isEmpty() && k > 0 && stk.peek() > ch) {
                stk.pop();
                k--;
           }
       }

       while(k-- > 0) {
         stk.pop();
       }

       StringBuilder sb = new StringBuilder();
       for(char ch: stk) {
        sb.append(ch);
       }

       while(sb.length() > 1 && sb.charAt(0) == 0)  { sb.deleteCharAt(0); }

       return sb.toString();
    } 
}
