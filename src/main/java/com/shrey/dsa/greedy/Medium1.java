package com.shrey.dsa.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Job {
    int id, dealine, profit;

    public Job(int id, int deadline, int profit) {
        this.id = id;
        this.dealine = deadline;
        this.profit = profit;
    }
}
class Meeting {
    int start, end, pos;

    public Meeting() {}

    public Meeting(int start, int end, int pos) {
        this.pos = pos;
        this.start = start;
        this.end = end;
    }
}

class meetingEnd implements Comparator<Meeting> {

    @Override
    public int compare(Meeting val1, Meeting val2) {
        
        if(val1.end < val2.end) return -1;
        else if(val1.end > val2.end) return 1;
        else if(val1.pos < val2.pos) return -1;

        return 1;
    }
}



public class Medium1 {

    static int[] jobSequencing(Job[] arr) {
        int len = arr.length;

        Arrays.sort(arr, (a, b) -> b.profit - a.profit);

        int maxDeadline = -1;
        for(int i=0; i<len; i++) {
            maxDeadline = Math.max(maxDeadline, arr[i].dealine);
        }

        int[] jobDeadline = new int[maxDeadline + 1];
        Arrays.fill(jobDeadline, -1);

        int count = 0, countProfit = 0;
        List<Integer> scheduledJobs = new ArrayList<>();

        for(int i=0; i<len; i++) {
            // search the place suitable for the current job
            // put id of that job over there 
            for(int j=arr[i].dealine; j>0; j--) {
                if(jobDeadline[j] == -1) {
                    // suitable for job
                    jobDeadline[j] = arr[i].id;           // we will have to do iteration for each
                                                            // so just put j instead of i
                    countProfit += arr[i].profit;       // profit from the main array
                    count++;
                    scheduledJobs.add(arr[i].id);       // add id of the job
                    break;          // avoid next search 
                }
            }
        }

        System.out.println(scheduledJobs + "\n");

        return new int[]{count, countProfit};
    }

    static int meetingsInRoom(int[] start, int[] end) {

        int len = start.length;
        Meeting[] arr = new Meeting[len];       // presents meetings
        //assign values of start and end in Data
        for(int i=0; i<len; i++) {
            arr[i] = new Meeting(start[i], end[i], i+1);        // (start, end, pos)
        }

        Arrays.sort(arr, new meetingEnd());
        // add first meeting 
        int[] ans = new int[len];     // data structure to store start, end, pos of the meeting
        ans[0] = arr[0].pos;

        int cnt = 1, freeTime = 0;          // already first meeting is assigned 
                                            // so atleast one meeting will be there
        for(int i=1; i<len; i++) {
            if(arr[i].start >= freeTime) {
                cnt++;
                freeTime = arr[i].end;
                ans[i] = arr[i].pos;
            }
        }

        return cnt;
    }

    static boolean canJumpAtLastIdx(int[] jump) {
        int len = jump.length;

        int maxJump = 0;
        for(int i=0; i<len; i++) {
            if(i > maxJump) {

                // we reached at index that is out of our max limit/ reach in arr
                // return false

                /*
                 for ex => if we take this arr => [3,2,1,0,4]
                 here maxJump for i=0 to i=3 is 3
                 now we reach at i=4(last index here) and maxJump is still 3
                 that means we have overcome the value of maximum jump we can do
                 so that will not follow the given condition anymore, so return false
                 */
                return false;
            } 

            maxJump = Math.max(maxJump, i + jump[i]);
            /*
             i + jump[i] => we can reach the index from i to i + jump[i]

             we won't take maxJump + jump[i]  => this might be indexOutOfBound in 
                                                 every/ most of cases

             for ex => [1, 2, 4, 1, 10, 2, 5]
             we can get to 1st index from 1 ( which is at 0th index )  maxJump = 1
             we can get to 4th index (4) from 2 (which is at 1st index) maxJump = 4

             we can get to last index (5) from 4 (
             which is at 2nd index => 2 + 4     ==> 2 -> curr index of arr & 4 -> value at curr index 
             ) maxJump = 6
             maxJump represents the maximum jump in the array till now 
             */
        }

        return true;
    }
    public static void main(String[] args) {
        int[] jump = {2, 3, 1, 0, 4};
        //System.out.println(canJumpAtLastIdx(jump));

        int[] start = {1,3,0,5,8,5};
        int end[] =  {2,4,5,7,9,9};
        //System.out.println(meetingsInRoom(start, end));

        Job[] arr = new Job[4];
        arr[0] = new Job(1, 4, 20);
        arr[1] = new Job(2, 1, 10);
        arr[2] = new Job(3, 2, 40);
        arr[3] = new Job(4, 2, 30);

        int[] ans = jobSequencing(arr);
        printArr(ans);

    }   

    static void printArr(int[] arr) {
        for(int i: arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}
