package SortingTechnique;

public class CountingSort {

    public static void counting_sort(int[] arr) {
        int maxVal = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++) {
            if(arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }

        int freq[] = new int[maxVal + 1];

        for(int i=0; i<arr.length; i++) {
            freq[arr[i]]++;
        }

        //sorting
        int j = 0;
        for(int i=0; i<freq.length; i++) {
            while(freq[i] > 0) {
                arr[j] = i;
                j++;
                freq[i]--;
            }
        }
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        return;
    }

    public static void main(String[] args) {
        int arr[] = {7, 5, 2, 1, 3, 3, 5, 10, 1, 1, 1};
        counting_sort(arr);
    }
}