package Hashing;

import java.util.*;

/*
    HashMap
    Linked HashMap
    Tree Map
*/

public class QuestionsMap {

    //Majority Element
    public static void majorityEle(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (Integer key : map.keySet()) {
            if(map.get(key) > arr.length/3) {
                System.out.print(key + " ");
            }
        }
    }

    //Valid Anagram
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(int i=0; i<t.length(); i++) {
            char ch = t.charAt(i);
            if(map.containsKey(ch)) {
                if(map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.get(ch)-1);
                }
            } else {
                return false;
            }
        }

        return map.isEmpty();
    }

    //Find Itinerary(journey) from Tickets
    /*
        "Chennai" -> "Bengaluru"
        "Mumbai" -> "Delhi"
        "Goa" -> "Chennai"
        "Delhi" -> "Goa"

        Itinerary = "Mumbai" -> "Delhi" -> "Goa" -> "Chennai" -> "Bengaluru"
        Why we start from Mumbai - Because Mumbai is a point where we don't come from any city (start = Mumbai)
                                   Journey or Path is combination (or pair) of FROM --> TO (Here, there is no 
                                   To of MUMBAI from the given cities/journies)   
    */
    /*
        Approach  - First find out starting pair -- Store data for FROM & TO, and check in TO which
                    city is not exist, that city will become our start point. We create two maps -
                    1st -- calc <from, to> and 2nd -- calc <to, from>, and match both maps key - if not
                    exists then that is our start point(present in FROM but not in TO)

                    Check from start point where we will go in original/given data -- now that point/city
                    will become my next start point and so on, till our FROM cannot exits

                    Time Complexity -- O(n)
    */
    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revMap = new HashMap<>();

        for(String key : tickets.keySet()) {
            revMap.put(tickets.get(key), key);
        }

        for(String key : tickets.keySet()) {
            if(!revMap.containsKey(key)) {
                return key; //starting key
            }
        }

        return null; //this case is never exists
    }
    //If data is given in another form(i.e. Matrix, List of Lists) then first convert it into HashMap
    public static void findItinerary(HashMap<String, String> tickets) {
        String start = getStart(tickets);
        System.out.print(start);
        for(String key : tickets.keySet()) {
            System.out.print(" -> " + tickets.get(start));
            start = tickets.get(start);
        }
    }

    //Largest subarray with 0 sum
    /*
        Approach I - Using two nested loop -- find all subarray sum and return largest subarray whose
                     sum is zero 
                     Time Complexity -- O(n*n)
        
        Approach II - subarray sum of i=1 to j is sum of j subarray minus sum of i subarray
                      i.e. sum[i+1, j] = sum[0, j] - sum[0, i]   
                      When we want zero sum then sum of j subarray should be equal to sum of j subarray
                      i.e. sum(j) - sum(i) 
                        or sum(j) - sum(i) = 0
                        or sum[i+1, j] = 0   
                      Now we use this property using HashMap to solve this problem
                      We create a HashMap of <sum, idx> (to track for which subarray what sum will be come)   
                      At each step we store unique sum along with its idx
                      We traverse the array (j) and check is this sum exists in HashMap (i) -- 
                      1. if exists means there is an subarray between j and i whose sum is zero then in this 
                         case our subarray length is equal to j-i, and we compare this length with maxLength
                         (to return largest subarray with 0 sum)
                      2. if not exists we store this sum in HashMap with idx (i)
                      Time Complexity -- O(n)
    */
    public static void larSubarrayWithZeroSum(int arr[]) {
        //<sum, idx> pair
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int len = 0;

        for(int j=0; j<arr.length; j++) {
            sum += arr[j];
            if(map.containsKey(sum)) {
                len = Math.max(len, j-map.get(sum)); //j-i
            } else {
                map.put(sum, j);
            }
        }

        System.out.println("Largest subarray with 0 sum = " + len);
    }

    //Subarray sum equal to k (return number of such subarray)
    /*
        Approach - Both approach are same as previous QS (Largest subarray with 0 sum)
                   (In previous QS our target value is fix i.e. 0 and we have to return
                   length of largest subarray, but here target value is k and we have to
                   return numbers of subarrays whose sum is equal to k)
                   Property :- sum[i+1, j] = sum[0, j] - sum[0, i] or
                               sum[i, j] = sum[0, j] - sum[0, i-1]
                   When we want sum equal to k then
                     sum(j) - sum(i) = k or
                     sum(j) = sum(i) + k
                   We use this property to calc no. of subarrays whose sum is equal to k
                   We create a HashMap of <sum, count> (to track the count how much time subarrays come with sum k)
                   At each step we store unique sum along with count
                   We traverse the array and search for value whose sum is equal to sum(j)-k in HashMap sum(i) -- 
                      1. if exists means there is an subarray whose sum is euqal to k then in this case we add 
                         our count in ans, present in map for this iteration and inc its count
                      2. if not exists we store this sum in HashMap with count 1
                   We put sum 0 and count 1 at first in HashMap beacause if our whole array or complete 
                   subarray sum is equal to k we need this
                   Time Complexity -- O(n)
    */
    public static void subarraySumEqualToK(int arr[], int k) {
        //<sum, count> pair
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0;
        int ans = 0;

        for(int j=0; j<arr.length; j++) {
            sum += arr[j]; //sum(j)
            if(map.containsKey(sum-k)) {
                ans += map.get(sum-k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {
        // HashMap<String, String> tickets = new HashMap<>();
        // tickets.put("Chennai", "Bengaluru");
        // tickets.put("Mumbai", "Delhi");
        // tickets.put("Goa", "Chennai");
        // tickets.put("Delhi", "Goa");

        // findItinerary(tickets);

        // int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};
        // larSubarrayWithZeroSum(arr);

        int arr[] = {10, 2, -2, -20, 10};
        int k = -10;
        subarraySumEqualToK(arr, k);
    }
}