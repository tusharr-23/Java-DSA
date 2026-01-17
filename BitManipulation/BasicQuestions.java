package BitManipulation;

public class BasicQuestions {

    // Check number is odd or even
    public static void checkEvenOrOdd(int n) {
        int bitMask = 1;
        if((n & bitMask) == 0) {
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }
    }

    //Check the number is power of two or not
    public static boolean isPowerOfTwo(int n) {
        return (n & (n-1)) == 0;
    }
    
    //Swap two numbers without using any third variable
    public static void swap(int a, int b) {
        System.out.println("Before swap a = " + a + " and b = " + b);

        //using XOR
        a = a^b;
        b = a^b;
        a = a^b;
        System.out.println("After swap a = " + a + " and b = " + b);
    }

    //Add 1 to an integer using Bit Manipulation.
    public static void addOneUsingBitM() {
        int x = 6;
        System.out.println(x + " + " + 1 + " is " + -~x);
        x = -4;
        System.out.println(x + " + " + 1 + " is " + -~x);
        x = 0;
        System.out.println(x + " + " + 1 + " is " + -~x);
    }

    //Convert uppercase characters to lowercase using bits
    public static void uppercaseToLowercase() {
        // Convert uppercase character to lowercase
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.println((char)(ch | ' '));
            // prints abcdefghijklmnopqrstuvwxyz
        }
    }

    public static void main(String[] args) {
        // checkEvenOrOdd(2);
        // System.out.println(isPowerOfTwo(16));
        // swap(2, 3);
        // addOneUsingBitM();
        uppercaseToLowercase();
    }
}