package DynamicProgramming;

public class KnapsackProblem {

    //0-1 Knapsack
    /*
        We can have at most two choices for an item -- a. include(1)    b. exclude(0)
        we can only include item when item weight <= capacity of bag
        If we have n item and w capacity and we add an item then now we call for n-1 items and our cpapcity remains
        capacity-weight of item
        if(wt <= W) //valid -- in this situation we have two choices
            1.include -- W-wt, i+1
            2.exclude -- W, i+1
        else    //not valid -- we have only one choice
            1.exclude -- W, i+1
        --->We can also start from last idx in this case we just need to decrease our idx

        Base Case 
            a. If our bag capacity is 0 or bag are not given then in this case ham kuch bag ma daal he nahi sakte
               items that we include = 0 and so ans = 0
            b. if we are going i=0 to n then i == n or 
               if we are going i=n to 0 then i == 0
               (if we reach i=0 or i=n then we don't have any item to add so ans = 0)
    */
    //Recursion -- O(2^n)
    public static int knapsack(int val[], int wt[], int W, int n) {
        if(W == 0 || n == 0) return 0;
        //idx of item = no. of item - 1
        if(wt[n-1] <= W) {  //valid
            //include
            int ans1 = val[n-1] + knapsack(val, wt, W-wt[n-1], n-1);
            //exclude
            int ans2 = knapsack(val, wt, W, n-1);
            return Math.max(ans1, ans2);
        } else {    //not valid
            //exclude
            return knapsack(val, wt, W, n-1);
        }
    }
    //Memoization -- O(n * W)
    public static int knapsackMemo(int val[], int wt[], int W, int n, int dp[][]) {
        if(W == 0 || n == 0) return 0;

        if(dp[n][W] != -1) return dp[n][W];

        if(wt[n-1] <= W) {  //valid
            //include
            int ans1 = val[n-1] + knapsackMemo(val, wt, W-wt[n-1], n-1, dp);
            //exclude
            int ans2 = knapsackMemo(val, wt, W, n-1, dp);
            dp[n][W] = Math.max(ans1, ans2);
            return dp[n][W];
        } else {    //not valid
            //exclude
            dp[n][W] = knapsackMemo(val, wt, W, n-1, dp);
            return dp[n][W];
        }
    }
    public static void printDP(boolean dp[][]) {
        for(int i=0; i<dp.length; i++) {
            for(int j=0; j<dp[0].length; j++) {
                System.out.print(dp[i][j] + "   ");
            }
            System.out.println();
        }
    }
    //Tabulation -- O(n * W)
    public static int knapsackTab(int val[], int wt[], int W) {
        int n = val.length;
        int dp[][] = new int[n+1][W+1];
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                int v = val[i-1];   //ith item val
                int w = wt[i-1];    //ith item wt
                if(w <= j) {    //valid
                    int incProfit = v + dp[i-1][j-w];
                    int excProfit = dp[i-1][j];
                    dp[i][j] = Math.max(incProfit, excProfit);
                } else {    //invalid
                    int excProfit = dp[i-1][j];
                    dp[i][j] = excProfit;
                }
            }
        }
        // printDP(dp);
        return dp[n][W];
    }

    //Target Sum Subset
    //Tabulation -- O(n * sum)
    public static boolean targetSumSubset(int[] arr, int sum) {
        int n = arr.length;
        boolean dp[][] = new boolean[n+1][sum+1];
        //i = items & j = target sum
        for(int i=0; i<n+1; i++) {
            dp[i][0] = true;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<sum+1; j++) {
                int v = arr[i-1];
                //include 
                if(v <= j && dp[i-1][j-v] == true) {
                    dp[i][j] = true;
                }//exclude
                else if(dp[i-1][j] == true) {
                    dp[i][j] = true;
                }
            }
        }

        printDP(dp);
        return dp[n][sum];
    }

    //Unbounded Knapsack
    public static int unboundedKnapsack(int val[], int wt[], int W) {
        int n = val.length;
        int dp[][] = new int[n+1][W+1];

        //We don't need to do this initialization because in java all values are filled with 0 by default
        //but for clearity of question/logic we are doing it -- in other languages we need to do this
        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<W+1; j++) {
            dp[0][j] = 0;
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++) {
                if(wt[i-1] <= j) {  //valid
                                        //include                    //exclude
                    dp[i][j] = Math.max(val[i-1] + dp[i][j-wt[i-1]], dp[i-1][j]);
                } else {    //invalid
                    dp[i][j] = dp[i-1][j];  //exclude
                }
            }
        }

        return dp[n][W];
    }

    //Coin Change
    public static int coinChange(int coins[], int sum) {
        int n = coins.length;
        int dp[][] = new int[n+1][sum+1];

        //initialize - sum is 0
        //i -> coins; j-> sum/change
        for(int i=0; i<n+1; i++) {
            dp[i][0] = 1;
        }
        for(int j=1; j<sum+1; j++) {
            dp[0][j] = 0;
        }
        //O(n*sum)
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<sum+1; j++) {
                if(coins[i-1] <= j) {   //valid
                    dp[i][j] = dp[i][j-coins[i-1]] + dp[i-1][j];
                } else {    //invalid
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[n][sum];
    }

    //Rod Cutting
    //weight => length; val => price; W => totalRod
    public static int rodCutting(int length[], int price[], int totalRod) {
        int n = price.length;
        int dp[][] = new int[n+1][totalRod+1];

        for(int i=0; i<n+1; i++) {
            for(int j=0; j<totalRod+1; j++) {
                if(i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
            }
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<totalRod+1; j++) {
                //valid
                if(length[i-1] <= j) {
                    dp[i][j] = Math.max(price[i-1] + dp[i][j-length[i-1]], dp[i-1][j]);
                } else {    //invalid
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[n][totalRod];
    }

    public static void main(String[] args) {
        // int val[] = {15, 14, 10, 45, 30};
        // int wt[] = {2, 5, 1, 3, 4};
        // int W = 7;
        // // System.out.println(knapsack(val, wt, W, val.length));
        // int dp[][] = new int[val.length+1][W+1];
        // for(int i=0; i<dp.length; i++) {
        //     for(int j=0; j<dp[0].length; j++) {
        //         dp[i][j] = -1;
        //     }
        // }
        // // System.out.println(knapsackMemo(val, wt, W, val.length, dp));
        // System.out.println(knapsackTab(val, wt, W));

        // int arr[] = {4, 2, 7, 1, 3};
        // int sum = 10;
        // System.out.println(targetSumSubset(arr, sum));

        // System.out.println(unboundedKnapsack(val, wt, W));

        // int coins[] = {2, 5, 3, 6};
        // // int sum = 10;
        // System.out.println(coinChange(coins, sum));

        // int length[] = {1, 2, 3, 4, 5, 6, 7, 8};
        // int price[] = {1, 5, 8, 9, 10, 17, 17, 20};
        // int rodLength = 8;
        // System.out.println(rodCutting(length, price, rodLength));
    }
}