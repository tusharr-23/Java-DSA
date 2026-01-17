package SortingTechnique;

public class BubbleSort {

    public static void bubble_sort(int[] arr) {
        int temp;
        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr.length-1-i; j++) {
                if(arr[j] > arr[j+1]) {
                    //swap
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        return;
    }


    public static void main(String[] args) {
        int arr[] = {7, 5, 2, 1, 3};
        bubble_sort(arr);
    }
}