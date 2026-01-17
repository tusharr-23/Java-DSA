import java.util.*;

public class Practice {

    public static void getAllCombs(int[] candidates, int idx, int target, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> combs) {

        if(idx == candidates.length || target < 0) {
            return;
        }

        if(target == 0) {
            if(!ans.contains(combs)) {
                ans.add(new ArrayList<>(combs));
            }
            return;
        }

        combs.add(candidates[idx]);
        //single
        getAllCombs(candidates, idx+1, target-candidates[idx], ans, combs);

        //multiple
        getAllCombs(candidates, idx, target-candidates[idx], ans, combs);

        combs.remove(combs.size()-1);

        //exclusion
        getAllCombs(candidates, idx+1, target, ans, combs);
    }


    public static int minimumOperations(int[] nums) {
        int hash[] = new int[101];
        int lastIdx = 0;

        for(int i=nums.length-1; i>=0; i--) {
            hash[nums[i]]++;
            if(hash[nums[i]] > 1) {
                lastIdx = i+1;
                break;
            }
        }

        if(lastIdx % 3 == 0) {
            return lastIdx / 3;
        }
        return lastIdx/3 + 1;
    }

    public static void sorting(int arr[]) {   
        int lg = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++) {
            lg = Math.max(lg, arr[i]);
        }
        int freq[] = new int[lg + 1];
        for(int i=0; i<arr.length; i++) {
            freq[arr[i]]++;  //freq 
        }
        int j = 0;
        for(int i=0; i<freq.length; i++) {
            while(freq[i] > 0) {
                arr[j++] = i;
                freq[i]--;
            }
        }

        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
 
    public static String digitSum(String s, int k) {
        // while (s.length() > k) {
        //     StringBuilder newString = new StringBuilder();
        //     for (int i = 0; i < s.length(); i += k) {
        //         int sum = 0;
        //         for (int j = i; j < i + k && j < s.length(); j++) {
        //             sum += s.charAt(j) - '0';
        //         }
        //         newString.append(sum);
        //     }
        //     s = newString.toString();
        // }
        // return s;

        if(s.length() <= k)
            return s;
        StringBuilder r = new StringBuilder();
        for(int i = 1, sum = 0; i <= s.length(); i++){
            sum += s.charAt(i - 1) - '0';
            if(i % k == 0 || i == s.length()){
                r.append(sum);
                sum = 0;
            }
        }
        return digitSum(r.toString(), k);
    }


    public static String defangIPaddr(String address) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<address.length(); i++) {
            if(address.charAt(i) == '.') {
                sb.append("[.]");
            } else {
                sb.append(address.charAt(i));
            }
        }
        return sb.toString();
    }

    public static boolean checkAlmostEquivalent(String word1, String word2) {
        int map1[] = new int[26];
        int map2[] = new int[26];
        for(int i=0; i<word1.length(); i++) {
            char currChar = word1.charAt(i);
            map1[currChar - 'a']++;
        }
        for(int i=0; i<word2.length(); i++) {
            char currChar = word2.charAt(i);
            map2[currChar - 'a']++;
        }
        for(int i=0; i<map1.length; i++) {
            int val = map1[i] - map2[i];
            int absVal = Math.abs(val);
            if(absVal > 3) {
                return false;
            }
        }
        for(int j=0; j<map1.length; j++) {
            System.out.print(map1[j] + " ");
        }
        System.out.println();
        for(int j=0; j<map2.length; j++) {
            System.out.print(map2[j] + " ");
        }
        return true;
    }

    public static List<String> cellsInRange(String s) {
        List<String> list = new ArrayList<>();
        int colSt = (int)s.charAt(0);
        int colEd = (int)s.charAt(3);
        int rowSt = Integer.parseInt(String.valueOf(s.charAt(1)));
        int rowEd = Integer.parseInt(String.valueOf(s.charAt(4)));

        for(int i=colSt; i<=colEd; i++) {
            for(int j=rowSt; j<=rowEd; j++) {
                list.add(Character.toString(i) + String.valueOf(j));
            }
        }

        return list;
    }
    public static void main(String[] args) {
    //     int [] candidates = {2,3,6,7};
    //     int target = 7;

    //     ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

    //     ArrayList<Integer> combs = new ArrayList<>();

    //     getAllCombs(candidates, 0, target, ans, combs);

    //     for(int i=0; i<ans.size(); i++) {
    //         ArrayList<Integer> currList = ans.get(i);

    //         for(int j=0; j<currList.size(); j++) {
    //             System.out.print(currList.get(j) + " ");
    //         }
    //         System.out.println();
    //     }

    //     int nums[] = {1,2,3,4,2,3,3,5,7};
    //     minimumOperations(nums);

        int nums[] = {5, 4, 9, 2, 1};
        // quickSort(nums, 0, nums.length-1);

        // for(int i=0; i<nums.length; i++) {
        //     System.out.print(nums[i] + " ");
        // }

        // String s = "11111222223";
        // int k = 3;

        // System.out.println(digitSum(s, k));

        // String address = "1.1.1.1";
        // System.out.println(defangIPaddr(address));

        // String word1 = "zzzyyy", word2 = "iiiiii";
        // System.out.println(checkAlmostEquivalent(word1, word2));

        // sorting(nums);

        String s = "K1:L2";
        System.out.println(cellsInRange(s));
    }
}