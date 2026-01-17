package ArrayLists;

import java.util.ArrayList;

public class PairSumProblem {

    //Sorted ArrayList
    public static boolean pairSum1(ArrayList<Integer> list, int target) {
        //Brute Force
        // for(int i=0; i<list.size(); i++) {
        //     for(int j=0; j<list.size(); j++) {
        //         if(list.get(i)+list.get(j) == target) {
        //             return true;
        //         }
        //     }
        // }

        //2 Pointer Approach -- it works only when arraylist is sorted  //O(n)
        int lp = 0;
        int rp = list.size()-1;

        while(lp != rp) {  //or lp < rp
            //case 1
            if(list.get(lp)+list.get(rp) == target) {
                return true;
            }
            //case 2
            if(list.get(lp)+list.get(rp) < target) {
                lp++;
            }
            //case 3
            else {
                rp--;
            }
        }

        return false;
    }

    //Sorted and Rotated ArrayList
    public static boolean pairSum2(ArrayList<Integer> list, int target) {
        //Brute Force -- Same as Previous Brute Force Approach

        //2 Pointer Approach  //O(n)
        int bp = -1;
        int n = list.size();
        for(int i=0; i<list.size(); i++) {
            if(list.get(i) > list.get(i+1)) {  //Breaking Point
                bp = i;
                break;
            }
        }

        int lp = bp+1; //Smallest
        int rp = bp;  //Largest

        while(lp != rp) {
            //Case 1
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            }
            //Case 2
            if(list.get(lp) + list.get(rp) < target) {
                lp = (lp+1) % n;
            } else { //Case 3
                rp = (n+rp-1) % n;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //Sorted and Rotated List
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(pairSum2(list, target));
    }
}