package com.shrey.dsa.greedy;

import java.util.*;

public class ActivitySelection {
    public static class Activity {
        int start, end;

        public Activity(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    static int maxActivitiesPerform(int[] start, int[] end) {
        List<Activity> activities = new ArrayList<>();
        
        
        for(int i=0; i<start.length; i++) {
            activities.add(new Activity(start[i], end[i]));
        }

        activities.sort(Comparator.comparingInt(a -> a.end));
        List<Activity> result = new ArrayList<>();
        result.add(activities.get(0));

        // initialize with 1
        int count = 1;
        int lastActivityEnd = activities.get(0).end;

        for(int i=1; i<activities.size(); i++) {
            Activity curr = activities.get(i);

            if(curr.start >= lastActivityEnd) {
                count++;
                result.add(activities.get(i));
                lastActivityEnd = curr.end;
            }
        }

        for(Activity activity: result) {
            System.out.println(activity.start + " " + activity.end);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end   = {2, 4, 6, 7, 9, 9};
        System.out.println(maxActivitiesPerform(start, end));
    }
}
