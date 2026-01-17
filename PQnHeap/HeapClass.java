package PQnHeap;

import java.util.*;

public class HeapClass {

    //Heap Implementation
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        //Insert into Heap
        public void add(int data) {
            arr.add(data);
            int x = arr.size()-1; //child idx
            int par = (x-1)/2;
            while(arr.get(x) < arr.get(par)) {
                //swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        //Peek Function
        public int peek() {
            return arr.get(0);
        }

        //Is Empty Function
        public boolean isEmpty() {
            return arr.size()==0;
        }

        //Delete in Heap
        public void heapify(int i) {
            int left = 2*i+1;
            int right = 2*i+2;
            int minIdx = i;

            if(left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }
            if(right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            if(minIdx != i) {
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
        }

        public int remove() {
            int data = arr.get(0);
            //step1 -- swap 1st and last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            //step2 -- delete last
            arr.remove(arr.size()-1);

            //step3 -- fix heap
            heapify(0);

            return data;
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

    //Nearby Cars
    static class Point implements Comparable<Point> {
        int x;
        int y;
        int distSq;
        int idx;
        public Point(int x, int y, int distSq, int idx) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
            this.idx = idx;
        }
        @Override
        public int compareTo(Point p2) {
            return this.distSq-p2.distSq;
        }
    }
    public static void nearbyCars(int pts[][], int k) {
        PriorityQueue<Point> pq = new PriorityQueue<>();
        for(int i=0; i<pts.length; i++) {
            int distSq = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];

            pq.add(new Point(pts[i][0], pts[i][0], distSq, i));
        }

        //nearest k cars
        for(int i=0; i<k; i++) {
            System.out.print("C" + pq.remove().idx + " ");
        }
    }

    //Connect N Ropes
    public static void connectNRopes(int ropes[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=0; i<ropes.length; i++) {
            pq.add(ropes[i]);
        }
        int cost = 0;
        while(pq.size() > 1) {
            int min = pq.remove();
            int min2 = pq.remove();
            cost += min+min2;
            pq.add(min+min2);
        }

        System.out.println("Cost to connect N ropes = " + cost);
    }

    //Find the k Weakest Soldier
    static class Row implements Comparable<Row> {
        int soldiers;
        int idx;
        public Row(int soldiers, int idx) {
            this.soldiers = soldiers;
            this.idx = idx;
        }
        @Override
        public int compareTo(Row r2) {
            if(this.soldiers == r2.soldiers) {
                return this.idx - r2.idx;
            } else {
                return this.soldiers - r2.soldiers;
            }
        }
    }
    public static void weakestSoldiers(int army[][], int k) {
        PriorityQueue<Row> pq = new PriorityQueue<>();
        for(int i=0; i<army.length; i++) {
            int count = 0;
            for(int j=0; j<army[0].length; j++) {
                if(army[i][j] == 1) {
                    count++;
                }
            }
            pq.add(new Row(count, i));
        }
        for(int i=0; i<k; i++) {
            System.out.print("Row" + pq.remove().idx + " ");
        }
    }

    //Sliding Window Maximum Or Maximum of all subarrays of size k
    static class Pair implements Comparable<Pair> {
        int val;
        int idx;
        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
        @Override
        public int compareTo(Pair p2) {
            return p2.val - this.val; //do reverse condition for descending order
        }
    }
    //This Qs is also done through dequeq takes O(n) TC which is more efficient than this solution
    public static void slidingWindowMax(int arr[], int k) {  //O(nlogk)
        //for n ele we have n-k+1
        int res[] = new int[arr.length-k+1];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        //step1 -- store k ele in pq first
        for(int i=0; i<k; i++) {
            pq.add(new Pair(arr[i], i));
        }
        //store first max ele in k size subarray/window
        res[0] = pq.peek().val;
        //treverse array from k to find max ele in k size subarray/window
        for(int i=k; i<arr.length; i++) {
            //remove ele from PQ until the peek ele is invalid for the curr window
            while(!pq.isEmpty() && pq.peek().idx <= (i-k)) {
                pq.remove();
            }

            pq.add(new Pair(arr[i], i));
            //store max ele in k size subarray/window
            res[i-k+1] = pq.peek().val;
        }

        //Print max  of all subarrays/windows of size k
        for(int i=0; i<res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }

    public static void main(String[] args) {
        Heap pq = new Heap();
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(5);

        int pts[][] = {{3, 3}, {5, -1}, {-2, 4}};
        // nearbyCars(pts, 2);
        int ropes[] = {2, 3, 3, 4, 6};
        // connectNRopes(ropes);
        int army[][] = {{1,0,0,0}, {1,1,1,1}, {1,0,0,0}, {1,0,0,0}};
        // weakestSoldiers(army, 2);

        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        // slidingWindowMax(arr, 3);
    }
}