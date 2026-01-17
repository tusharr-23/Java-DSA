package Recursion;

public class Basics {

    //Print number from n to 1 (Decreasing Order)
    public static void printDec(int n) {
        if(n == 1) {
            System.out.print(n);
            return;
        }
        System.out.print(n + " ");
        printDec(n-1);  // recursion after print
    }

    //Print number from 1 to n (Increasing Order)
    public static void printInc(int n) {
        if(n == 1) {
            System.out.print(n + " ");
            return;
        }
        // recursion before print
        printInc(n-1);             //This func repeatedly call recursively until it reaches base case, After reaches
        System.out.print(n + " "); // base case it returns and execute remaining statements
    }

    //Print factorial of a number n | Time and space compx - O(n) because of call stack are formed upto n
    public static int printFactorial(int n) {
        if(n == 0) {
            return 1;
        }
        // int fnm1 = printFactorial(n-1);
        int fn = n * printFactorial(n-1);
        return fn;
    }

    //Print sum of first n natural numbers
    public static int calcSum(int n) {
        if(n == 1) {
            return 1;
        }
        int snm1 = calcSum(n-1);
        int sum = n + snm1;
        return sum;
    }

    //Print nth fibonacci number | Time compx - O(2^n) and Space compx - O(n)
    public static int fib(int n) {
        if(n == 0 || n == 1) {
            return n;
        }
        int fnm1 = fib(n-1);
        int fnm2 = fib(n-2);
        int fn = fnm1 + fnm2;
        return fn;
    }

    //Check if a given array sorted or not
    public static boolean issorted(int arr[], int i) {
        if(i == arr.length-1) {
            return true;
        }
        if(arr[i] > arr[i+1]) {
            return false;
        }
        return issorted(arr, i+1);
    }

    //Write a func to find the first occurence of an element in an array
    public static void firstOcc(int arr[], int i, int key) {
        if(i == arr.length) {
            System.out.println("Key not found");
            return;
        }
        if(arr[i] == key) {
            System.out.println("Found at idx : " + i);
            return;
        }
        firstOcc(arr, i+1, key);
    }

    //Write a func to find the last occurence of an element in an array
    public static int lastOcc(int arr[], int i, int key) {
        if(i == arr.length) {
            return -1;
        }
        int isFound = lastOcc(arr, i+1, key);
        if(isFound == -1 && arr[i] == key) {
            return i;
        }
        return isFound;
    }

    // x to the power n
    public static int power(int x, int n) {
        if(n == 0) {
            return 1;
        }
        // return x * power(x, n-1);  -- O(n)

        //optimize -- O(log n)
        int halfPower = power(x, n/2);
        int halfPowerSq = halfPower * halfPower;
        if(n % 2 != 0) {  //n is odd
            halfPowerSq = x * halfPowerSq;
        }

        return halfPowerSq;
    }

    //Print digits in string i.e. 2 = two
    public static void printDigits(int n) {
        //Array stores number according to their index
        String arr[] = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten"};

        if(n == 0) {
            return;
        }

        int lastDigit = n % 10;
        printDigits(n / 10);
        System.out.print(arr[lastDigit] + " ");
    }


    public static void main(String[] args) {
        // int arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3};
        // int n = 5;
        // printDec(n);
        // printInc(n);
        // System.out.println(printFactorial(n));
        // System.out.println(calcSum(n));

        // System.out.println(fib(n));
        //for series --
        // for(int i=0; i<n; i++){
        // System.out.print(fib(i) + " ");
        // }

        // System.out.println(issorted(arr, 0));
        // firstOcc(arr, 0, 5);
        // System.out.println(lastOcc(arr, 0, 5));
        // System.out.println(power(5, 3));

        printDigits(2003);

    }
}