package DynamicProgramming;

import java.util.Arrays;
import java.util.HashSet;

public class LCSProblem {

    /*--------------------------------------------------------------------------------------------------------------*/
    //Longest Common Subsequence
    /*
        A subsequence of a string is new string generated from the original string with some characters (can be none)
        deleted without changing the relative order of the remaining characters.
        i.e. "abcdefgh" -- "abdg" and "abh" are subsequences but "ba" is not because 'b', 'a' k baad hai org string ma to 
        subsequence ma bhii baad ma he aana chahiye tha -- means order of char should be same in subseq as org string

        Approach --
        case 1 - if char of both string are same then we call func again by decreasing both strings length
                 i.e. char[n] (str1, n) == char[m] (str2, m)
                      call for (str1, n-1) (str2, m-1)
        case 2 - char are not same then we have choice*** either we decrease the length of str1 or str2
                 i.e. either (n-1, m) or (n, m-1)
                 and we return max from both choices
        decrease length means remove last char

        Base Case -- if our one of the string length becomes zero then our LCS = 0 i.e. n=0 || m=0 

    */
    public static int lcs(String str1, String str2, int n, int m) {
        if(n == 0 || m == 0) return 0;

        //case 1 -- same
        if(str1.charAt(n-1) == str2.charAt(m-1)) {
            return lcs(str1, str2, n-1, m-1) + 1;
        }
        //case 2 -- diff
        else {
            int ans1 = lcs(str1, str2, n-1, m);
            int ans2 = lcs(str1, str2, n, m-1);
            return Math.max(ans1, ans2);
        }

    }

    //Memoization -- O(n*m)
    public static int lcsMemo(String str1, String str2, int n, int m, int dp[][]) {
        if(n == 0 || m == 0) return 0;

        if(dp[n][m] != -1) {
            return dp[n][m];
        }
        //case 1 -- same
        if(str1.charAt(n-1) == str2.charAt(m-1)) {
            return dp[n][m] = lcsMemo(str1, str2, n-1, m-1, dp) + 1;
        }
        //case 2 -- diff
        else {
            int ans1 = lcsMemo(str1, str2, n-1, m, dp);
            int ans2 = lcsMemo(str1, str2, n, m-1, dp);
            return dp[n][m] = Math.max(ans1, ans2);
        }

    }

    //Jaha par bhi mujhe diagonal se answer lena pad jaye means when we have same char -- we add that char in our
    //answer if asked to print the Longest Common Subsequence
    //Tabulation -- O(n*m)
    public static int lcsTab(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();

        int dp[][] = new int[n+1][m+1];
        //initialization when n == 0 || m == 0 then we have lcs length = 0 i.e. where i=0 || j=0
        //we don't need to initialize these idx with zero because array can be initialized with 0 by default 
        //in java but for clearity we do it
        for(int i=0; i<n+1; i++) {
            for(int j=0; j<m+1; j++) {
                if(i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
            }
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                //case 1 -- same
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                }
                //case 2 -- diff
                else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }

        return dp[n][m];
    }

    //Longest Common Substring
    /*
        A substring is a contiguous sequence of characters within a string
        (Variation Of LCS***)

        Approach --
            1. char same -- len + 1 (len is length from left substring) i.e.
                (str1, n, str2, m) and nth == mth (char are same) then (str1, n-1, str2, m-1) + 1
            2. char diff -- 0

            (i, j) -- length of str1 is i and str2 is j --> what is the length of longest common substring
            initialization -- if n == 0 || m == 0 then longest common substring length is also zero

            Final answer --
             in lcs it stores in last idx i.e. n, m but in substring this is not necessary it ends at last idx -
             it can be lie at any idx so for this we maintain a ans variable that stores (or calc) max(ans, dp[i][j])
             - we check this max condition when our char are same

        Time and Space Complexity -- O(n*m)
    */
    public static int longestCommonSubstring(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];
        int ans = 0;

        //initiatize
        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<m+1; j++) {
            dp[0][j] = 0;
        }
        //bottom up
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                    ans = Math.max(ans, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return ans;
    }

    //Longest Increasing Subsequence
    //(Variation of LCS)
    /*
        LIS** --> longest common sorted unique subsequence
        Approach --
            1. hashset -> unique elements
            2. store in arr2 (and sort it) -- length = m, and org arr -- length = m
                call lcs for them -- answer of lcs is my lis
    */
    public static int lcs(int arr1[], int arr2[]) {
        int n = arr1.length;
        int m = arr2.length;
        int dp[][] = new int[n+1][m+1];

        //initiatize
        for(int i=0; i<n+1; i++) {
            dp[i][0] = 0;
        }
        for(int j=0; j<m+1; j++) {
            dp[0][j] = 0;
        }
        //bottom up
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) {
                if(arr1[i-1] == arr2[j-1]) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                } else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[n][m];
    }
    public static int lis(int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
            set.add(arr[i]);
        }
        int arr2[] = new int[set.size()];   //sorted unique els
        int i = 0;
        for(int num : set) {
            arr2[i] = num;
            i++;
        }

        Arrays.sort(arr2);  //ascending

        return lcs(arr, arr2);
    }

    //Edit Distance
    /*
        Approach --
            1. If char are same then we don't need to do any operation, our work is now to convert remaining substring
               i.e. str1(n) str2(m) --> str1(n-1) str2(m-1). Jitna kaam str1(n) ko str2(m) ma convert karne ma lagta
               utna he kaam str1(n-1) ko str(m-1) ma convert karne ma lagega because char is same
            2. Diff - we have choices for op. means we can perform add, delete or replace (any one)
               i. add -- our problem remains : str1(n) str2(m-1) + 1    (1 is for because we use one operation here)
               ii. delete -- our problem remains : str1(n-1) str2(m) + 1
               iii. replace -- our problem remains : str1(n-1) str2(m-1) + 1
               Because we want min number of operation so we take min of these operations i.e. min(i, ii, iii)

            (i, j) means -- i is length of str1 and j is length of str2 then what will be the min operations
                            so we can convert str1 into str2
            initialization -- 
                case1 : str1 is completely 0 so we need operations = length of str2 (add all char present in str2)
                case2 : str2 is completely 0 so we need operations = length of str1 (delete all char present in str1)
    */
    public static int editDistance(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];

        //initialize
        for(int i=0; i<n+1; i++) {
            for(int j=0; j<m+1; j++) {
                if(i == 0) {    //case1
                    dp[i][j] = j;
                }
                if(j == 0) {    //case2
                    dp[i][j] = i;
                }
            }
        }

        //bottom up
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++) { 
                if(str1.charAt(i-1) == str2.charAt(j-1)) {  //same
                    dp[i][j] = dp[i-1][j-1];
                } else {    //diff
                    int add = dp[i][j-1] + 1;
                    int delete = dp[i-1][j] + 1;
                    int replace = dp[i-1][j-1] + 1;
                    dp[i][j] = Math.min(add, Math.min(delete, replace));
                }
            }
        }

        return dp[n][m];
    }
    /*
        String Conversion
        Convert str1 to str2 with only insertion and deletion.
        Print number of deletions and insertions

        str1 = "pear" str2 = "sea"
        ans = 3 (2 - delete and 1 - insert) i.e. delete p and r, & insert s

        (Variation of Edit Distance)

        Agar mujhe k str1 ko str2 ma convert karna hai jisme sirf insert and delete allowed hai to uss case ma mere
        paas ye cheej nikal kar aati hai ki app chahe delete ya insert kardo par jo chej ase ki ase bach jaygi wo 
        be wale characters hoge jo dono strings k lcs ma aate hoge
        Agar mujhe str1 ko str2 ma convert karna hai to uss ko convert karnne ka direct nahi indirect tarika dikhta 
        hu -- pahale to ma isko lcs ma convert kar du (findout the lcs of both strings) and delete extra characters
        from str1 (jo lcs ma nahi aate) -- these are the delete wale characters and my insert wale characters are -
        jo str2 ma hai lakin str1 ma nahi hai 
        i.e. delete operations -- str1 length - lcs
             insert operations -- str2 length - lcs
        if we delete x characters and insert y characters then total operations is 
        x(delete operations) + y(insert operations)
    */


    //Wildcard Mathching
    /*
      LCS***
      BC (initialization)
      i. When both string and pattern are zero(empty) then it matches always i.e. TRUE
      ii. If pattern is zero but string not then it never matches i.e. FALSE
      iii. If string is zero but pattern not then
            a. if pattern contains '*' only then TRUE -- we have to check that '*' ko to mane empty k sath match 
               kardiya par kya waki ka empty k sath match ho raha hai i.e. jth tho consider karliya ab (j-1)th
               raha gye -- kya (j-1)th ab empty k sath match hota hai ?
            b. otherwise FALSE means it contains '?' or any other characters

      case 1 -
         a. if ith and jth char are same then now we have to check that i-1 and j-1 will match ? T/F
         b. if ith is any char but jth is '?' then similarly we have to check that i-1 and j-1 will match ? T/F
            i.e. if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?')
      case 2 - if we have '*' in jth place then 
               a. ignore it i.e. assume we matched it we empty string. Ex - s = "aa" and p = "aa*", and now check 
                  that i and j-1 will match ? T/F
               b. include it(match with char or sequence or char) and now check that i-1 and j will match ? T/F
               --> We return TRUE if we get TRUE from any of these condtions of case 2
      case 3 - return FALSE if condition is not fall in case 1 or case 2 
               (any case rather than case 1 and case 2 return FALSE)  
    */ 
   public static boolean isMatch(String s, String p) {
      int n = s.length();
      int m = p.length();
      boolean dp[][] = new boolean[n+1][m+1];

      //initialization
      //pattern = " " and s = " "
      dp[0][0] = true;
      //pattern = " "
      for(int i=1; i<n+1; i++) {
         dp[i][0] = false;
      }
      //s = " "
      for(int j=1; j<m+1; j++) {
         if(p.charAt(j-1) == '*') {
            dp[0][j] = dp[0][j-1];
         }
         //By default values are false so we don't initialize remaining indexes
      }

      //bottom up
      for(int i=1; i<n+1; i++) {
         for(int j=1; j<m+1; j++) {
            //case -> ith char == jth char || jth char == '?'
            if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?') {
               dp[i][j] = dp[i-1][j-1];
            }  //jth char == "*"
            else if(p.charAt(j-1) == '*') {
                          //match       //ignore
               dp[i][j] = dp[i-1][j] || dp[i][j-1];
            } else {
               dp[i][j] = false;
            }
         }
      }

      return dp[n][m];
   }

    public static void main(String[] args) {
        // String str1 = "abcdge";
        // String str2 = "abedg"; //lcs = "abdg" -- length = 4
        // int n = str1.length();
        // int m = str2.length();
        // int dp[][] = new int[n+1][m+1];
        // for(int i=0; i<n+1; i++) {
        //     for(int j=0; j<m+1; j++) {
        //         dp[i][j] = -1;
        //     }
        // }
        // System.out.println(lcsMemo(str1, str2, n, m, dp));
        // System.out.println(lcsTab(str1, str2));

        // String str1 = "ABCDE";
        // String str2 = "ABGCE";
        // System.out.println(longestCommonSubstring(str1, str2));

        // int arr[] = {50, 3, 10, 7, 40, 80};
        // System.out.println(lis(arr));

        // String str1 = "intention";
        // String str2 = "execution";
        // System.out.println(editDistance(str1, str2));

        // String s = "baaabab";
        // String p = "*****ba*****ab";
        // System.out.println(isMatch(s, p));
    }
}