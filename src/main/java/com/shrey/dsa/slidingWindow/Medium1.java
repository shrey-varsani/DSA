package com.shrey.dsa.slidingWindow;

public class Medium1 {

    static int noOfSubstrContainingAllThreeDiffCharsBrute(String str) {
        int count = 0;
        for(int i=0; i<str.length(); i++) {
            int[] freq = new int[3];
            for(int j=i; j<str.length(); j++) {
                freq[str.charAt(j) - 'a']++;

                // check for valid 
                if(freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {
                    count += (str.length() - j);
                    break;
                }
            }
        }

        return count;
    }

    static int noOfSubstrContainingAllThreeDiffChars(String str) {
        // str contains only a, b and c
        int[] lastSeen = {-1, -1, -1};
        int count = 0;
        for(int i=0; i<str.length(); i++) {
            lastSeen[str.charAt(i) - 'a'] = i;

            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1) {
                // valid substring
                count = count + ( 1 + Math.min(Math.min(lastSeen[1], lastSeen[2]), Math.min(lastSeen[0], lastSeen[1])));
            }
        }

        return count;
    }

    static int maxPointsWithCards(int[] nums, int k) {

        // [1, 2, 3, 4, 5, 6]
        // k => size of window
        int len = nums.length;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        
        // [1, 2, 3, 4, 5, 6]
        for(int i=0; i<k; i++) {
            sum += nums[i];
        }

        maxSum = sum;
        
        // rightSum and leftSum
        int rightSum = 0;
        for(int i=0; i<k; i++) {
            sum -= nums[k-1-i];
            rightSum += nums[len - 1 - i];
            maxSum = Math.max(maxSum, rightSum + sum);
        }

        return maxSum;
    }

    static int subArrWithGivenSum(int[] arr, int target) {
        int len = arr.length;

        if(target < 0) return 0;
        int l = 0, r = 0, sum = 0, cnt = 0;
        while(r < len) {
            sum += arr[r];

            while(sum > target) {
                sum -= arr[l];
                l++;
            }

            cnt += (r - l + 1);
            r++;
        }

        return cnt;
    }

    static int countSubArrWithGivenSum(int[] arr, int target) {
        return subArrWithGivenSum(arr, target) - subArrWithGivenSum(arr, target - 1);
    }

    static int maxConsecutiveOnesIII(int[] arr, int k){
        // given arr is binary
        // return the max no of consecutive 1's after flipping at most 
        // k zeroes

        int zeroes = 0;
        int right = 0, left = 0;
        int max = 0;

        while (right < arr.length) {
            if(arr[right] == 0) {
                zeroes++;
            }

            // else => 1 (since the given arr is binary)
            // no of zeroes > k
            if(zeroes > k) {
                /*
                 * don't do while(zeroes > k) {
                 *      // 
                 * as left++ will increase without any condition
                 * it will give out of bound error
                 * 
                 *  as we haven't put any condition on left pointer
                 * }
                 */
                // shrink window => left++;

                if(arr[left] == zeroes) {
                    zeroes--;
                }
                left++;
            }

            // correct window => update max
            if(zeroes == k) {
                max = Math.max(max, (right - left + 1));
            }
            right++;
        }

        return max;
    }
    public static void main(String[] args) {
        int[] bin = {1, 1, 0, 1, 0, 0, 1};
        int target = 3;
        //System.out.println(countSubArrWithGivenSum(bin, target));

        String str = "ccabcc";
        //System.out.println(noOfSubstrContainingAllThreeDiffChars(str));

        int[] arr = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        System.out.println(maxConsecutiveOnesIII(arr, 3));
    }
}
