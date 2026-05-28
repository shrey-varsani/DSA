package com.shrey.dsa.stacks_queues.monotonicStackQueue;

import java.util.*;

public class AsteroidCollision {
    public int[] asteroidCollision(int[] asteroids) {
        int len = asteroids.length;

        Stack<Integer> stk = new Stack<>();
        for(int i=0; i<len; i++) {
            int curr = asteroids[i];

            if(curr > 0) stk.push(curr);
            else {
                while (!stk.isEmpty() && -curr > stk.peek() && stk.peek() > 0) {
                    stk.pop();
                }

                if(stk.isEmpty() || stk.peek() < 0) stk.push(curr);
                if(stk.peek() == -curr) stk.pop(); 
            }
        }

        
        int size = stk.size();
        int[] res = new int[size];
        int idx = size - 1;
        while(!stk.isEmpty()) {
            res[idx--] = stk.pop();
        }

        return res;
    }
}
