package SortingTechnique;

public class HeapSort {

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    //Heap Sort
    //Time Complexity -- O(nlogn)
    /*
        For ascending order -- create maxHeap
        For descending order -- create minHeap
    */
    public static void heapify(int arr[], int i, int size) {
        int left = 2*i+1;   //left child
        int right = 2*i+2;  //right child
        int maxIdx = i;     //assuming that our root is max

        //Compare root, leftChild, rightChild -- find max from them
        if(left < size && arr[maxIdx] < arr[left]) {
            maxIdx = left;
        }
        if(right < size && arr[maxIdx] < arr[right]) {
            maxIdx = right;
        }

        //If our max node is not root then we do swap
        if(maxIdx != i) {
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            heapify(arr, maxIdx, size);
        }
    }

    public static void heapSort(int arr[]) { //Ascending order
        int n = arr.length;
        //step1 -- build maxHeap
        for(int i=n/2; i>=0; i--) {
            heapify(arr, i, n);
        }

        //step2 -- push largest ele at last
        for(int i=n-1; i>0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, 0, i);
        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 8, 2, 5, -5};

        heapSort(arr);

        printArr(arr);
    }

}