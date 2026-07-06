package DynamicProgramming;
import java.util.*;

public class CatalanProblem {

    //Catalan's Number
    /*
        Fixed values -- catlan of 0 = catlan of 1 = 1 i.e. C0 = C1 = 1
        Now, Cn = C0*Cn-1 + C1*Cn-2 + C2*Cn-3 + . . . . + Cn-1*C0
        Means go from 0 to n-1 and n-1 to 0 and do there multiplication and then add them

        Approach -
        1. Base Case -- if C0 || C1  return 1
        2. Run loop from 0 to n-1 and call recursion such that
            ans += catalan(i)*catalan(n-i-1)
            -- ans is basically the catalan of n

        DP -- We have only one variable so dp[n+1] (store the value before returning it) -- Memoization

        Tabulation --
        i. meaning of dp[i] --> ith catalan
        ii. initialization --> my base case is my initialization (smallest problem)
        iii. fill array with bottom up manner --
            loop from i=2 to n-1 -- ye loop ith catalan calc karwa raha hai
                loop from j=0 to i-1 -- calc catalan for a number i or Ci (which is Cn in rec)
                    Ci += Cj * Ci-j-1 or
                    dp[i] += dp[j] * dp[i-j-1]
    */
    //Recursion
    public static int catalanRec(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }

        int ans = 0;
        for(int i=0; i<=n-1; i++) {
            ans += catalanRec(i) * catalanRec(n-i-1);
        }

        return ans;
    }
    //Memoization
    public static int catalanMemo(int n, int dp[]) {
        if(n == 0 || n == 1) {
            return 1;
        }
        if(dp[n] != -1) return dp[n];

        int ans = 0;
        for(int i=0; i<n; i++) {
            ans += catalanMemo(i, dp) * catalanMemo(n-i-1, dp);
        }

        return dp[n] = ans;
    }
    //Tabulation -- O(n*n)
    public static int catalanTab(int n) {
        int dp[] = new int[n+1];
        dp[0] = dp[1] = 1;

        for(int i=2; i<=n; i++) {  //Ci
            for(int j=0; j<i; j++) {
            dp[i] += dp[j] * dp[i-j-1];   //Ci += Cj * Ci-j-1
            }
        }

        return dp[n];
    }

    //Counting Trees
    /*
      Find number of all possible BSTs with given n nodes
      **There is two variation of this question in 1st one we are given n number of nodes(current question)
        and int 2nd one we are given a array. But both can be solved in the same way (in 2nd variant number
        of nodes = length of array)
      Structure will always same for any n values
      
      Approach - 
      If n = 0 then we can form one BST (BST with null node)
      If n = 1 then we can form again one BST (node with the given value)
      If n = 2 then we can form two BSTs only

      if we have n nodes and 
      mane ek node ko root choose karliya to ab mere pass kitne ways h n-1 ko left or right ma add karne k
      **When calc total ways a sequence come and this sequence is same as catalan's number sequence
      i.e. for n = 3 (L = left and R = right)
           L(0 nodes)*R(2 nodes) + L(1 nodes)*R(1 nodes) + L(2 nodes)*R(0 nodes) or
           C3 = C0*C2 + C1*C1 + C2*C0
           Total Ways = 5
    */
    public static int countBST(int n) {
        int dp[] = new int[n+1];
        dp[0] = dp[1] = 1;

        for(int i=2; i<=n; i++) {  
            //Ci -> BST (i nodes) -> dp[i]
            for(int j=0; j<i; j++) {
            int left = dp[j]; //how we arrange left subtree nodes
            int right = dp[i-j-1]; //how we arrange right subtree nodes
            dp[i] += left * right;
            }
        }

        return dp[n];
    }

    //Mountain Ranges or Mountains & Valleys
    /*
      Given up stroke and down stroke
      at any moment the number of down strokes cannot be more than number of up strokes
      count --> possible mountain ranges

      Approach -
       1. If n = 0 (we dont' have any pair of up & down stroke) then we assume that we have 1 mountain range
          If n = 1 (/ - up stroke & \ - down stroke) then we can form 1 mountain range i.e. /\
          If n = 2 (2 pair - / \ / \) then we can form 2 mountain ranges
            i.e. /\/\  &  /\     (1 - form by putting outside & 2 - form by putting inside, of first pair)
                         /  \
         ma ek pair le luga aur dekhuga ki iss pair k andar kitne aane(pai) chahiye aur bahar kitne hone chahiye
         if we have n pairs take one pair and check for n-1 how much can come outside and inside
         for n = 3 (M = mountains)
             //inside  //outside     //inside  //outside     //inside  //outside
            M(0 pair)*M(2 pair)  +  M(1 pair)*M(1 pair)  +  M(2 pair)*M(0 pair)   or
            C3 = C0*C2 + C1*C1 + C2*C0
            (sequence of catalan's number)
            i.e. Cn = C0*Cn-1 + C1*Cn-2 + C2*Cn-3 + . . . . + Cn-1*C0
                 M0*Mn-1 + M1*Mn-2 + M2*Mn-3 + . . . .
                 n pairs -> Cn mountain ranges (for n pairs Cn mountain ranges can be form)
                 so for n pairs we can find the Cn catalan number and this is also our mountain ranges for it
    */
    public static int mountainRanges(int n) {
        int dp[] = new int[n+1];
        dp[0] = dp[1] = 1;

        for(int i=2; i<n+1; i++) {  
            //i pairs -> mountain ranges => Ci
            for(int j=0; j<i; j++) {
            int inside = dp[j];
            int outside = dp[i-j-1];
            dp[i] += inside * outside;
            }
        }

        //n pairs
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(catalanRec(n));
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(catalanMemo(n, dp));
        System.out.println(catalanTab(n));

        System.out.println(countBST(4));
    }
}