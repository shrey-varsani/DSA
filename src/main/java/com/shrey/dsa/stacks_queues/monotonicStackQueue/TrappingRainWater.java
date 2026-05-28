package com.shrey.dsa.stacks_queues.monotonicStackQueue;

public class TrappingRainWater {
    public int trap(int[] height) {
        int res = 0;

        int len = height.length;

        int left = 0, right = 0;
        int total = 0;
        
        for(int i=0; i<len; i++) {
            // cal max for both left and right side
            

            for(int j=0; j<=i; j++) {
                left = Math.max(left, height[j]);   
            }

            for(int j=i; j<len; j++) {
                right = Math.max(right, height[i]);
            }

            int waterAtI = Math.min(left, right) - height[i];

            total += waterAtI;
            // pick up min for boundry limit
        }

        return total;
    } 

    public int trapBetter(int[] height) {
        int len = height.length;

        int[] left = new int[len];
        int[] right = new int[len];

        int res = 0;

        left[0] = height[0];
        for(int i=1; i<len; i++) {
            left[i] = Math.max(left[i-1], height[i]);
        }

        right[len-1] = height[len-1];
        for(int i=len-2; i>=0; i--) {
            right[i] = Math.max(right[i+1], height[i]);
        }

        for(int i=0; i<len; i++) {
            res += Math.min(left[i], right[i]) - height[i];
        }

        return res;
    }

    public int trapBest(int[] height) {
        int len = height.length;

        int left = 0, right = len - 1;
        int res = 0;

        int leftMax = 0, rightMax = 0;
        while(left < right) {
            leftMax = Math.max(left, height[left]);
            rightMax = Math.max(right, height[right]);

            if(leftMax < rightMax) {
                res += leftMax - height[left];
                left++;
            } else {
                res += rightMax - height[right];
                right--;
            }
        }

        return res;
    }
}
