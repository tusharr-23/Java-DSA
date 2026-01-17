package Recursion;

public class BasicsImportant {

    //Tiling Problem
    public static int tilingProblem(int n) { //2 x n (floor size)
        //base case
        if(n == 0 || n == 1) {
            return 1;
        }
    
        //vertical choice
        int fnm1 = tilingProblem(n-1);

        //horizontal choice
        int fnm2 = tilingProblem(n-2);

        int totalWays = fnm1 + fnm2;
        return totalWays;
    }

    //Remove duplicate
    public static void removeDuplicates(String str, int idx, StringBuilder sb, boolean map[]) {
        //Base case
        if(idx == str.length()) {
            System.out.println(sb);
            return;
        }
        //Kaam
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true) {
            // duplicate
            removeDuplicates(str, idx+1, sb, map);
        }
        else {
            map[currChar - 'a'] = true;
            removeDuplicates(str, idx+1, sb.append(currChar), map);
        }
    }

    //
    public static int friendsPairing(int n) {
        if(n == 1 || n == 2) {
            return n;
        }
        //Choice
        //Single
        int fnm1 = friendsPairing(n-1);

        //Pair
        int fnm2 = friendsPairing(n-2);
        int pairWays = (n-1) * fnm2;

        //total ways
        int totalWays = fnm1 + pairWays;
        return totalWays;
    }

    public static void main(String[] args) {
        // System.out.println(tilingProblem(4));
        // removeDuplicates("appnacollege", 0, new StringBuilder(""), new boolean[26]);
        System.out.println(friendsPairing(3));
    }
}