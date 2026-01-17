package Greedy;

import java.util.*;

public class Questions {

    // ---------------------------------------- Question 1 ---------------------------------------- //
    // Min Absolute Difference Pairs
    public static void minAbsDiffPairs(int A[], int B[]) {
        //Sorting -- a/c greedy if we subs min with min then we get minimum abs
        Arrays.sort(A);
        Arrays.sort(B);

        int minDiff = 0;

        for(int i=0; i<A.length; i++) {
            minDiff += Math.abs(A[i] - B[i]);
        }

        System.out.println("Min absolute diff of pairs = " + minDiff);
    }

    // ---------------------------------------- Question 1 ---------------------------------------- //
    //Max Length Chain of Pairs

    public static void chainOfPairs(int pairs[][]) {
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int chainLen = 1;
        int chainEnd = pairs[0][1];  //Last selected pair end  or chain end

        for(int i=1; i<pairs.length; i++) {
            if(pairs[i][0] > chainEnd) {
                chainLen++;
                chainEnd = pairs[i][1];
            }
        }

        System.out.println("Max length of chain = " + chainLen);
    }

    // ---------------------------------------- Question 1 ---------------------------------------- //
    //Indian Coins
    public static void IndianCoins(Integer[] coins, int amount) {
        Arrays.sort(coins, Comparator.reverseOrder()); // we also run reverse loop instead of reversing array
        int countOfCoin = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<coins.length; i++) {
            if(coins[i] <= amount) {
                while(coins[i] <= amount) {
                    countOfCoin++;
                    ans.add(coins[i]);
                    amount -= coins[i];
                }
            }
        }

        System.out.println("Min number of coins/notes to make change = " + countOfCoin);
        System.out.println(ans);
    }
    public static void main(String[] args) {
        // int A[] = {4, 1, 8, 7};
        // int B[] = {2, 3, 6, 5};
        // minAbsDiffPairs(A, B);

        // int pairs[][] = {{5, 24}, {39, 60}, {5, 28}, {27, 40}, {50, 90}};
        // chainOfPairs(pairs);

        // Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        // int amount = 590;
        // IndianCoins(coins, amount);
    }
}