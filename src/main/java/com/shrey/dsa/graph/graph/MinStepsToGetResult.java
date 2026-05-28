package com.shrey.dsa.graph.graph;

import java.util.*;

public class MinStepsToGetResult {

    class Pair {
        int res, steps;

        public Pair(int res, int steps) {
            this.res = res;
            this.steps = steps;
        }
    }

    public int stepsToEvaluateResult(int[] arr, int start, int dest) {
        if(start == dest) return 0;
        
        PriorityQueue<Pair> que = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.steps, b.steps)
        );

        que.offer(new Pair(start, 0));

        int[] res = new int[100000];
        Arrays.fill(res, (int)(1e9));
        res[0] = 0;

        int mod = 100000;

        while (!que.isEmpty()) {
            Pair pair = que.poll();

            int r = pair.res;
            int steps = pair.steps;

            if(steps > res[r]) continue;

            for(int it: arr) {
                int compute = (it * r) % mod;
                if(steps + 1 < res[compute]) {
                    res[compute] = steps + 1;

                    if(compute == dest) return steps + 1;
                    que.offer(new Pair(compute, steps + 1));
                }
            }
        }

        return -1;
    }
}