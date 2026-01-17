package DivideNConquer;

public class InversionCount {

    public static int countInv(int arr[], int start, int end) {
        if(start >= end) {
            return 0;
        }
        int mid = (start + end)/2;
        int leftInv = countInv(arr, start, mid);
        int rightInv = countInv(arr, mid+1, end);
        int crossInv = merge(arr, start, end);

        return leftInv + rightInv + crossInv;
    }

    public static int merge(int[] arr, int start, int end) {
        int sz = (end - start) + 1;
        int mid = (start + end)/2;
        int sortedArr[] = new int[sz];
        int i = start, j = mid + 1, idx = 0, ans = 0;

        while(i <= mid && j <= end) {
            if(arr[i] > arr[j]) {  // inversion
                ans += (mid - i) + 1;
                sortedArr[idx++] = arr[j++];
            } else {
                sortedArr[idx++] = arr[i++];
            }
        }
        while(i <= mid) {
            sortedArr[idx++] = arr[i++];
        }
        while(j <= end) {
            sortedArr[idx++] = arr[j++];
        }

        for(i=0; i<sz; i++) {
            arr[i + start] = sortedArr[i];
        }

        return ans;
    }
    
    public static void main(String[] args) {
        int arr[] = {2, 4, 1, 3, 5};
        int ans = countInv(arr, 0, arr.length-1);
        System.out.println(ans);
    }
}