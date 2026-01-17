package OneDArrays;

public class MaxSubarraysSum {

//Kadane's Algorithm
    public static int kadanes(int number[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for(int i=0; i<number.length; i++) {
            cs += number[i];
            if(cs < 0) {
                cs = 0;
            }
            ms = Math.max(cs, ms);
        }
        return ms;
    }

    public static void main(String[] args) {
        int number[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        System.out.println(kadanes(number));
    }
}