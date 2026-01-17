import java.util.*;

public class LeetCode {

    public static String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        int idx = 0;

        while(idx < s1.length()) {
            if(s1.charAt(idx) == s2.charAt(idx)) {
                idx++;
            } else {
                break;
            }
        }

        return idx == 0 ? "" : s1.substring(0, idx);
    }


    private static boolean isConsonant(char ch) {
        return (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u');
    }

    private static boolean isAllVowelsPresent(int freq[]) {
        return (freq['a' - 'a'] > 0 && freq['e' - 'a'] > 0 && freq['i' - 'a'] > 0 
        && freq['o' - 'a'] > 0 && freq['u' - 'a'] > 0);
    }

    public static long atLeast(String word, int k) {
        long count = 0;
        int currConsonant = 0;
        int freq[] = new int[26];
        int n = word.length();
        int left = 0;
        
        for(int right=0; right<n; right++) {
            char ch = word.charAt(right);

            if(isConsonant(ch)) {
                currConsonant++;
            }
            freq[ch - 'a']++;

            while(currConsonant >= k && isAllVowelsPresent(freq)) {
                count += (n - right);
                char c = word.charAt(left);

                if(isConsonant(c)) {
                    currConsonant--;
                }
                freq[c - 'a']--;
                left++;
            }
        } 

        return count;
    }

    public static int minCapability(int[] nums, int k) {
        int start = Integer.MAX_VALUE;
        int end = Integer.MIN_VALUE;
        int ans = 0;

        for(int num : nums) {
            if(num > end) {
                end = num;
            }
            if(num < start) {
                start = num;
            }
        }

        while(start <= end) {
            int mid = start + (end-start)/2;
            if(isRobberyPossible(mid, nums, k)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public static boolean isRobberyPossible(int capability, int nums[], int minHouse) {
        int housesRobbed = 0;

        for(int i=0; i<nums.length; i++) {
            if(nums[i] <= capability) {
                housesRobbed++;
                i++;  //skip for adjacent condition
            }
            if(housesRobbed >= minHouse) return true;
        }

        return false;
    }

    public static void intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0;
        int j = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        while(i < nums1.length && j < nums2.length) {
            if(nums1[i] == nums2[j]) {
                ans.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i] < nums2[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println(ans);
    }


    public static long repairCars(int[] ranks, int cars) {
        long start = Long.MAX_VALUE;
        long end = Long.MIN_VALUE;

        for(int rank : ranks) {
            end = Math.max(end, rank);
            start = Math.min(start, rank);
        }
        end = end * cars * cars;
        long ans = 0;

        while(start <= end) {
            long mid = start + (end-start)/2;
            if(isCarsRepaired(ranks, mid, cars)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public static boolean isCarsRepaired(int ranks[], long time, int carsToBeRepaired) {
        long carRepaired = 0;
        for(int rank : ranks) {
            carRepaired += (long) (Math.sqrt((1.0 * time) / rank));
            if(carRepaired >= carsToBeRepaired) return true;
        }
        return false;
    }


    public static int minOperations(int[] nums) {
        int ans = 0;
        for(int i=0; i<nums.length-2; i++) {
            if(nums[i] == 0) {
                ans++;
                int k=i;
                while(k < i+3) {
                    if(nums[k] == 0) {
                        nums[k] = 1;
                    } else {
                        nums[k] = 0;
                    }
                    k++;
                }
            }
        }
        for(int i=0; i<nums.length; i++) {
            if(nums[i] != 1) {
                return -1;
            }
        }
        return ans;
    }


    public static int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> sm = new ArrayList<>();
        ArrayList<Integer> lg = new ArrayList<>();
        int pivotCount = 0;

        for(int i=0; i<nums.length; i++) {
            if(nums[i] == pivot) {
                pivotCount++;
            } else if(nums[i] < pivot) {
                sm.add(nums[i]);
            } else {
                lg.add(nums[i]);
            }
        }
        while(pivotCount != 0) {
            sm.add(pivot);
            pivotCount--;
        }
        int k = 0;
        for(int i=0; i<sm.size(); i++) {
            nums[k] = sm.get(i);
            k++;
        }
        for(int i=0; i<lg.size(); i++) {
            nums[k] = lg.get(i);
            k++;
        }
        return nums;
    }

    public static String removeOccurrences(String s, String part) {
        // StringBuilder sb = new StringBuilder();
        // int m = part.length();

        // for(char ch : s.toCharArray()) {
        //     sb.append(ch);
        //     if(sb.length() >= m) {
        //         String sub = sb.substring(sb.length() - m);
        //         if(sub.equals(part)) {
        //             sb.setLength(sb.length() - m);
        //         }
        //     }
        // }

        // return sb.toString();

        int m=part.length();
        StringBuilder sb = new StringBuilder(s);
        int idx=sb.indexOf(part);
        while(idx!=-1){
            sb.delete(idx,idx+m);
            idx=sb.indexOf(part);
        }
        return sb.toString();
    }



    public static boolean helper(int[] weights, int days, int capacity) {
        int currCap = weights[0];
        int currDays = 1;
        for(int i=1; i<weights.length; i++) {
            currCap += weights[i];
            if(currCap > capacity) {
                currDays++;
                currCap = weights[i];
            }
        }
        return (currDays <= days);
    }
    public static int shipWithinDays(int[] weights, int days) {
        int maxVal = weights[0];
        int sum = weights[0];

        // maxval (when weights.length == days) and sum (when we have only one day)
        for(int i=1; i<weights.length; i++) {
            maxVal = Math.max(maxVal, weights[i]);
            sum += weights[i];
        }
        int low = maxVal, high = sum;
        int ans = -1;
        // binary search for the minimum valid capacity
        while(low <= high) {
            int mid = low + (high-low)/2;
            if(helper(weights, days, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }


    public static void helper(int[] nums, int idx, int n, List<List<Integer>> result, List<Integer> curr) {
        if(idx == n) {
            result.add(new ArrayList<>(curr));
            return;
        } // not picked
        helper(nums, idx+1, n, result, curr);
        // picked
        curr.add(nums[idx]);
        helper(nums, idx+1, n, result, curr);
        curr.remove(curr.size()-1);
    }
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        helper(nums, 0, nums.length, result, new ArrayList<>());
        return result;
    }


    public static int findXorTotal(int[] nums, int idx, int xor) {
        //base case
        if(idx == nums.length) return xor;
        int pick = findXorTotal(nums, idx + 1, xor ^ nums[idx]);
        int Nopick = findXorTotal(nums, idx + 1, xor);

        return pick + Nopick;
    }
    public static int subsetXORSum(int[] nums) {
        return findXorTotal(nums, 0, 0);
    }


    public static void main(String[] args) {
        // int []nums = {2,7,9,3,1};
        // int k = 2;
        // System.out.println(minCapability(nums, k));

        // int []nums1 = {1, 2, 2, 1};
        // int nums2[] = {2, 2};
        // intersect(nums1, nums2);

        // int []nums = {0,1,1,1,0,0}; 
        // System.out.println(minOperations(nums));

        // int []nums = {9,12,5,10,14,3,10};
        // int pivot = 10;
        
        // pivotArray(nums, pivot);
        // for(int i=0; i<nums.length; i++) {
        //     System.out.print(nums[i] + " ");
        // }

        // String s = "daabcbaabcbc", part = "abc";
        // System.out.println(removeOccurrences(s, part));

        // int []weights = {3,2,2,4,1,4};
        // int days = 3;
        // System.out.println(shipWithinDays(weights, days));

        int []nums = {1,2,3};
        System.out.println(subsets(nums));
    }
}

