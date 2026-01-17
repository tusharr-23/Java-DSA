package Hashing;
import java.util.*;

public class QuestionsSet {

    /*
        HashSet
        Linked HashSet
        Tree Set
    */

    //Count Distinct Elements
    /*
        Approach I(Brute Force) - We use two nested loop -- 1st loop on given array to get curr ele & 2nd loop
                                  on res array to check whether the curr ele present in res array or not -- if
                                  not present then we add it in res else skip it and returns size of res array.
                                  Time Complexity -- O(n*n)

        Approach II - We use HashSet and store ele (HashSet store only unique/distinct ele)
                      Time Complexity -- O(n)
    */
    public static void distEle(int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
            set.add(arr[i]);
        }

        System.out.println("Ans = " + set.size());
    }

    //Union and Intersection of 2 Arrays
    /*
        Union -- unique ele present in both sets
        Intersection -- common and unique ele from both the sets
        i.e. set1 = {7, 3, 9} and set2 = {6, 3, 9, 2, 9, 4}
             Union = {7, 3, 9, 6, 2, 4} and Intersection = {3, 9}
    */
    /*
        Approach I(Brute Force) - First we sort both the arrays and then traverse them to calculate
                                  intersection and union
                                  Time Complexity -- O(nlogn + mlogm)

        Approach II - Union - Make a HashSet and store both arrays ele in it. (union = set.size())
                      Intersection - store all elements of any one array in HashSet and treverse second array
                                     and compare its elements with HashSet ele -- check if they exists in HashSet
                                     or not - if exists then that ele are common (do count++ and remove that ele  
                                     from HashSet), if not then ele are not common. (intersection = count)
                      Time Complexity -- O(n+m)
    */
    public static void calcUnionAndIntersection(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();

        //Union
        for(int i=0; i<arr1.length; i++) {
            set.add(arr1[i]);
        }
        for(int i=0; i<arr2.length; i++) {
            set.add(arr2[i]);
        }
        //Print HashSet ele -- if asked to print union
        System.out.println("Union = " + set.size());

        //Intersection
        set.clear();
        for(int i=0; i<arr1.length; i++) {
            set.add(arr1[i]);
        }
        int count = 0;
        for(int i=0; i<arr2.length; i++) {
            if(set.contains(arr2[i])) {
                count++;
                set.remove(arr2[i]);  //Also print this ele while removing - if asked to print intersection
            }
        }
        System.out.println("Intersection = " + count);
    }



    public static void main(String[] args) {
        
    }
}