package BitManipulation;

public class Operations {

// Get ith bit
    public static int getIthBit(int n, int i) {
        int bitMask = n<<i;
        if((n & bitMask) == 0) {
            return 0;
        }
        else {
            return 1;
        }
    }

// Set ith bit
    public static int setIthBit(int n, int i) {
        int bitmask = 1<<i;
        return n | bitmask;
    }

// clear ith bit
    public static int clearIthBit(int n, int i) {
        int bitmask = ~(1<<i);
        return n & bitmask;
    }    

// Update ith bit
    public static int updateIthBit(int n, int i, int newBit) {
        //Approach -- I
        // if(newBit == 0) {
        //     return clearIthBit(n, i);
        // }
        // else {
        //     return setIthBit(n, i);
        // }

        //Approach -- II
        n = clearIthBit(n, i);
        int bitMask = newBit<<i;
        return n | bitMask;
    }
    
// Clear last ith bit
    public static int clearIBits(int n, int i) {
        int bitMask = (~0)<<i;
        return n & bitMask;
    }    

// Clear range of bits
    public static int clearBitsinRange(int n, int i, int j) {
        int a = ((~0) << (j+1));
        int b = (1<<i) - 1;
        int bitMask = a | b;
        return n & bitMask;
    }    

    public static void main(String[] args) {
        // System.out.println(getIthBit(5, 1));
        // System.out.println(setIthBit(10, 2));
        System.out.println(clearIthBit(10, 1));
    }
}