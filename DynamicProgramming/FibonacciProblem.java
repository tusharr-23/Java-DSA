package DynamicProgramming;
import java.util.*;

public class FibonacciProblem {

    /*
        To calc fib of 6 we calc fib of 2 five times -- Hence repetition (ye koi useful repetition nahi hai ham same 
        chij he calc krr rahe hai) -- this is the drawback of the recursion -- we calc same things many times -- that is 
        why code becomes inefficient. So for this we can make a mechanicm that if we calc value for a number then we store 
        it  -- use any storage i.e. we can use a array to store the values for a particular number if it is already 
        calculated
        DP is nothing but **Advanced Recursion (Bss hame identify karna hai ki kin problems ma hamara kuch sub problem
        bar bar solve horaha hai -- repeatedly solve ho raha hai, jisko mujhe bar bar solve karne ki jarurat nahi hai)
        Ek choti problem ko solve kar ke mane usse store kara liya this process is called **MEMOIZATION means
        Store the solution of small problems so we can use it if needed without calculating it repeatedly, due
        to this our TC will reduce. It is one of the ways of implementing DP in Computer Science
    */
    //Time Complexity -- Before DP -- exponantial O(2^n) and after it -- liner O(n) (kyuki har level par ab do call nahi
    //lag rahe -- one sided call legagi aur uss se he already calc ho jayga values that we need later) means recursion
    //tree now becomes skewed tree
    public static int fib(int n, int f[]) { //O(n)
        if(n == 0 || n == 1) return n;
        if(f[n] != 0) return f[n];  //fib(n) is already calculated
        f[n] = fib(n-1, f) + fib(n-2, f);   //if not first we store it and then return it
        return f[n];
    }
    /*
        jo recursion ma base case hota hai wo tabulation ma initialization step ma ho jata hai
    */
    public static int fibTabulation(int n) {    //O(n)
        int dp[] = new int[n+1];
        dp[0] = 0;  //although we don't need to write it because in java by default all idx have value 0
        dp[1] = 1;

        for(int i=2; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }

    //Climbing Stairs
    //Count ways to reach the nth stairs. The person can climb either 1 or 2 stairs at a time
    //Recursion
    public static int countWays(int n) {    //O(2^n)
        // if(n == 1 || n == 2) return n;
        if(n == 0) return 1;    //if we are standing at the ground then there is 1 way i.e. we don't take any jump
        if(n < 0) return 0;
        return countWays(n-1) + countWays(n-2);
    }

    //DP -- Memoization
    public static int countWaysMemoization(int n, int ways[]) {   //O(n)
        if(n == 0) return 1;
        if(n < 0) return 0;
        if(ways[n] != -1) return ways[n];   //already calculated
        ways[n] = countWaysMemoization(n-1, ways) + countWaysMemoization(n-2, ways);
        return ways[n];
    }

    //DP -- Tabulation
    public static int countWaysTabulation(int n) {   //O(n)
        int dp[] = new int[n+1];
        dp[0] = 1;
        for(int i=1; i<=n; i++) {
            if(i == 1) {
                dp[i] = dp[i-1] + 0;    //Because i-2 for 1 is less then 0 i.e. way = 0
            } else {
                dp[i] = dp[i-1] + dp[i-2];
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int f[] = new int[n+1]; //n+1 because we calc fib from 0 to n(initially har ek idx par 0 store hoga by default)
        System.out.println(fib(n, f));
        System.out.println(fibTabulation(n));

        System.out.println(countWays(5));
        int ways[] = new int[n+1];
        Arrays.fill(ways, -1);  //initialize with -1
        System.out.println(countWaysMemoization(5, ways));
        System.out.println(countWaysTabulation(n));
    }
}