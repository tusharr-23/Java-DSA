package Greedy;

import java.util.*;

public class ActivitySelection {
    public static void main(String[] args) {
        // int start[] = {10, 12, 20};
        // int end[] = {20, 25, 30};

        // //end time basis start
        // int maxAct = 0;
        // ArrayList<Integer> ans = new ArrayList<>();

        // //1st Activity
        // maxAct = 1;
        // ans.add(0);
        // int lastEnd = end[0];

        // for(int i=1; i<end.length; i++) {
        //     if(start[i] >= lastEnd) {
        //         //activity select
        //         maxAct++;
        //         ans.add(i);
        //         lastEnd = end[i];
        //     }
        // }

        // If given end time is not sorted then we form a 2D array and then sort it on the basis of end time
        int start[] = {0, 1, 3, 5, 5, 8};
        int end[] = {6, 2, 4, 7, 9, 9};

        //Sorting
        int activities[][] = new int[start.length][3];

        for(int i=0; i<activities.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        //1st Activity
        maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];

        for(int i=0; i<end.length; i++) {
            //activity select
            if(activities[i][1] >= lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }


        System.out.println("Max Activity = " + maxAct);
        for(int i=0; i<ans.size(); i++) {
            System.out.print("A"+ans.get(i) + " ");
        }
    }
} 