package SortingTechnique;

public class SelectionSort {

    public static void selection_sort(int[] arr) {
        int temp;
        
        for(int i=0; i<arr.length-1; i++) {
            int minPos = i;
            for(int j=i+1; j<arr.length; j++) {
                //finding out min value element
                if(arr[minPos] > arr[j]) {
                    minPos = j;
                }
            }
            //swap
            temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        return;
    }

    public static void main(String[] args) {
        int arr[] = {7, 5, 2, 1, 3};
        selection_sort(arr);
    }
}