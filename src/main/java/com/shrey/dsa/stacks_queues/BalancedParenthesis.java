package com.shrey.dsa.stacks_queues;

import java.util.Stack;

public class BalancedParenthesis {

    static boolean validParenthesis(String str) {
        int len = str.length();

        Stack<Character> stk = new Stack<>();
        for(char ch: str.toCharArray()) {
            if(ch == '[' || ch == '(' || ch =='{') stk.push(ch);

            else {          // ch is closed parenthesis

                if(stk.isEmpty()) return false;     // no opening for current 
                                                    // closing
                char lastChar = stk.pop();

                if((ch == ']' && lastChar != '[') 
                || (ch == '}' && lastChar != '{')
                || (ch == ')' && lastChar != '(')) {
                    return false;
                }
            }
        }

        return stk.isEmpty();
    }
    public static void main(String[] args) {
        String str = "()[{}()]";
        String str2 = "()[{)]";

        System.out.println(validParenthesis(str2));
    }
}
