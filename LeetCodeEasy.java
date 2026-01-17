import java.util.*;

public class LeetCodeEasy {

    public static boolean divideArray(int[] nums) {
        int freq[] = new int[501];
        for(int i=0; i<nums.length; i++) {
           freq[nums[i]]++;
        }

        for(int i=1; i<=500; i++) {
            if(freq[nums[i]] % 2 != 0) {
                return false;
            }
        }
        return true; 
    }    
        public String smallestNumber(String pattern) {
            int n = pattern.length();
            boolean[] used = new boolean[10];
            StringBuilder result = new StringBuilder();
    
            backtrack(pattern, 0, new int[n + 1], used, result);
            return result.toString();
        }
    
        public boolean backtrack(String pattern, int index, int[] num, boolean used[], StringBuilder result) {
            if(index > pattern.length()) {
                for(int i=0; i<num.length; i++) {
                    result.append(num[i]);
                }
                return true;  //Found the valid lexicographically smallest number
            }
    
            for(int digit=1; digit<=9; digit++) {
                if(!used[digit] && (index == 0 || isValid(num[index - 1], digit, pattern.charAt(index - 1)))) {
                    used[digit] = true;
                    num[index] = digit;
                    if(backtrack(pattern, index+1, num, used, result)) {
                        return true;
                    }
                    num[index] = 0;
                    used[digit] = false;  //Backtrack
                }
            }
            return false;
        }
        public boolean isValid(int lastDigit, int currDigit, char condition) {
            return (condition == 'I' && lastDigit < currDigit) || (condition == 'D' && lastDigit > currDigit);
        }

        public String findLatestTime(String s) {
            char[] time = s.toCharArray();

            if(time[0] == '?') {
                time[0] = (time[1] == '?' || time[1] < '2') ? '1' : '0';
            }
            if(time[1] == '?') {
                time[1] = (time[0] == '1') ? '1' : '9';
            }
            if(time[3] == '?') {
                time[3] = '5';
            }
            if(time[4] == '?') {
                time[4] = '9';
            }

            return new String(time);
        }


        public static boolean canBeIncreasing(int[] nums) {
            ArrayList<Integer> list = new ArrayList<>();
            for(int i=1; i<nums.length; i++) {
                if(nums[i-1] < nums[i]) {
                    list.add(i-1);
                }
            }
            for(int i=1; i<list.size(); i++) {
                if(list.get(i-1) > list.get(i)) {
                    return false;
                }
            }
            return true;
        }


        public static String clearDigits(String s) {
            StringBuilder sb = new StringBuilder();
            int n = s.length();

            for(int i=0; i<n; i++) {
                if(!Character.isDigit(s.charAt(i))) {
                    sb.append(s.charAt(i));
                } else {
                    if(sb.length() != 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                }
            }
            return sb.toString();
        }

        public static boolean areAlmostEqual(String s1, String s2) {
            int count = 0;
            int i = 0;
            int j = 0;

            for(int p=0; p<s1.length(); p++) {
                if(s1.charAt(p) != s2.charAt(p)) {
                    count++;
                    if(count>2) return false;
                    else {
                        if(count == 1) i = p;
                        else j = p;
                    }
                }
            }
            return (s1.charAt(i) == s2.charAt(j) && s2.charAt(i) == s1.charAt(j));
        }


        public static String longestNiceSubstring(String s) {
            // if(s.length() < 2) return "";
            // Set<Character> set = new HashSet<>();
    
            // for(char c : s.toCharArray()) set.add(c);
            // for(int i=0; i<s.length()-1; i++) {
            //     if(set.contains(Character.toUpperCase(s.charAt(i))) && 
            //     set.contains(Character.toLowerCase(s.charAt(i)))) {
            //         continue;
            //     }
            //     String subs1 = longestNiceSubstring(s.substring(0, i));
            //     String subs2 = longestNiceSubstring(s.substring(i+1));
            //     return (subs1.length() >= subs2.length() ? subs1 : subs2);
            // }
            // return s;

            if (s.length() < 2) return "";

            Set<Character> set = new HashSet<>();
            for (char c : s.toCharArray()) set.add(c);

            for (int i = 0; i < s.length(); i++) {
                if (set.contains(Character.toUpperCase(s.charAt(i))) && set.contains(Character.toLowerCase(s.charAt(i)))) {
                    continue;
                }
                // If a character breaks the "nice" condition, split and recurse
                String subs1 = longestNiceSubstring(s.substring(0, i));
                String subs2 = longestNiceSubstring(s.substring(i + 1));

                return subs1.length() >= subs2.length() ? subs1 : subs2;
            }

            return s;
        }

        public static void intersection(int[] nums1, int[] nums2) {
            HashSet<Integer> set = new HashSet<>();
            for(int n2 : nums2) {
                set.add(n2);
            }
            ArrayList<Integer> list = new ArrayList<>();
            for(int n1 : nums1) {
                if(set.contains(n1)) {
                    list.add(n1);
                    set.remove(n1);
                }
            }
            int res[] = new int[list.size()];
            for(int i=0; i<list.size(); i++) {
                res[i] = list.get(i);
            }
        }

        public static List<Integer> lastVisitedIntegers(int[] nums) {
           List<Integer> ans = new ArrayList<>(), seen = new ArrayList<>();

           for(int i=0, ptr=0; i<nums.length; i++) {
                if(nums[i] == -1) {
                    ptr++;
                    if(ptr <= seen.size()) {
                        ans.add(seen.get(seen.size() - ptr));
                    } else {
                        ans.add(-1);
                    }
                } else {
                    seen.add(nums[i]);
                    ptr = 0;
                }
           }
           return ans;
        }


        public static int minimumSum(int num) {
            int numArr[] = new int[4];
            int k=0;
            while(num != 0) {
                numArr[k++] = num % 10;
                num = num/10;
            }
            Arrays.sort(numArr);
            
            int n1 = numArr[0] * 10 + numArr[numArr.length-1];
            int n2 = numArr[1] * 10 + numArr[numArr.length-2];

            return n1+n2;
        }


        public static int findMax(int[][] grid, int sRow, int sCol) {
            int maxVal = Integer.MIN_VALUE;
            for(int i=sRow; i<sRow+3; i++) {
                for(int j=sCol; j<sCol+3; j++) {
                    maxVal = Math.max(maxVal, grid[i][j]);
                }
            }
            return maxVal;
        }
        public static int[][] largestLocal(int[][] grid) {
            int n = grid.length;
            int res[][] = new int[n-2][n-2];

            for(int i=0; i<n-2; i++) {
                for(int j=0; j<n-2; j++) {
                    res[i][j] = findMax(grid, i, j);
                } 
            }
            return res;
        }


        public static boolean isPrefixAndSuffix(String str1, String str2) {
            if(str1.length() > str2.length()) {
                return false;
            }
            for(int i=0; i<str1.length(); i++) {
                if(str1.charAt(i) != str2.charAt(i)) {
                    return false;
                }
            }
            int k = str2.length()-1;
            for(int i=str1.length()-1; i>=0; i--) {
                if(str1.charAt(i) != str2.charAt(k--)) {
                    return false;
                }
            }
            return true;
        }
        public static int countPrefixSuffixPairs(String[] words) {
            int count = 0;
            for(int i=0; i<words.length; i++) {
                for(int j=i+1; j<words.length; j++) {
                    if(isPrefixAndSuffix(words[i], words[j])) {
                        count++;
                    }
                }
            }
            return count;
        }


        public List<Integer> findDisappearedNumbers(int[] nums) {
            List<Integer> list = new ArrayList<>();
            cycleSort(nums);

            for(int i=0; i<nums.length; i++) {
                if(nums[i] != i+1) {
                    list.add(i+1);
                }
            }

            return list;
        }
        public void cycleSort(int nums[]) {
            int n = nums.length;
            int idx = 0;
            while(idx < n) {
                int ele = nums[idx];
                int correctPos = ele - 1;
                if(nums[idx] != nums[correctPos]) {  //swap
                    int temp = nums[idx];
                    nums[idx] = nums[correctPos];
                    nums[correctPos] = temp;
                } else {
                    idx++;
                }
            }
        }


        public static int[] frequencySort(int[] nums) {
            int n = nums.length;
            HashMap<Integer, Integer> freq = new HashMap<>();
            for(int num : nums) {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }
            Integer temp[] = new Integer[freq.size()];
            int i = 0;
            for(Integer key : freq.keySet()) {
                temp[i] = key;
                i++;
            }
            Arrays.sort(temp, new Comparator<Integer>() {
                public int compare(Integer a, Integer b) {
                    if(freq.get(a) == freq.get(b)) {
                        return b-a;
                    }
                    return freq.get(a) - freq.get(b);
                }
            });
            i = 0;
            for(int key : temp) {
                int f = freq.get(key);
                for(int j=0; j<f; j++) {
                    nums[i] = key;
                    i++;
                }
            }
            return nums;
        }

        public static long maximumTripletValue(int[] nums) {
            // long max = 0;
            // for(int i=0; i<nums.length-2; i++) {
            //     for(int j=i+1; j<nums.length-1; j++) {
            //         for(int k=j+1; k<nums.length; k++) {
            //             long curr = (nums[i] - nums[j]) * nums[k];
            //             max = Math.max(max, curr);
            //         }
            //     }
            // }
            // return max;

            int n = nums.length;
            long res = 0;
            int imax = 0, dmax = 0;
            for (int num: nums) {
                res = Math.max(res, (long) dmax * num);
                dmax = Math.max(dmax, imax - num);
                imax = Math.max(imax, num);
            }
            return res;
        }

        public static String decodeMessage(String key, String message) {
            char[] map = new char[26];
            int i = 0;
            for(char ch : key.toCharArray()) {
                if(i < 26 && ch != ' ' && map[ch - 'a'] == 0) {
                    map[ch - 'a'] = (char)(i + 'a');
                    i++;
                }
            }
            StringBuilder sb = new StringBuilder();
            for(char ch : message.toCharArray()) {
                sb.append(ch == ' ' ? ' ' : map[ch - 'a']);
            }
            return sb.toString();
        }


    public static void main(String[] args) {
        // String str = "ab3c";
        // System.out.println(clearDigits(str));

        // String s = "YazaAay";
        // System.out.println(longestNiceSubstring(s));

        // int []nums1 = {1,2,2,1}, nums2 = {2,2};
        // intersection(nums1, nums2);

        // int nums[] = {1,2,-1,-1,-1};
        // System.out.println(lastVisitedIntegers(nums));

        // int num = 2239;
        // System.out.println(minimumSum(num));

        // String words[] = {"a","abb"};
        // System.out.println(countPrefixSuffixPairs(words));

        // int nums[] = {1,1,2,2,2,3,5};
        // frequencySort(nums);
        // for(int i=0; i<nums.length; i++) {
        //     System.out.print(nums[i] + " ");
        // }
        
        // int nums[] = {12,6,1,2,7};
        // System.out.println(maximumTripletValue(nums));

        String key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv";
        System.out.println(decodeMessage(key, message));
    }
}