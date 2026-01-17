package Strings;

public class PracticeQs {

    public static boolean isPalindrome(String str) {  //O(n)
        for(int i=0; i<str.length()/2; i++) {
            if(str.charAt(i) != str.charAt(str.length()-i-1)) {
                return false;
           }
        }
        return true;
    }


    public static float getShortestPath(String path) {  //O(n)
        int x = 0, y = 0;
        for(int i=0; i<path.length(); i++) {
            char dir = path.charAt(i);
            //South
            if(dir == 'S') {
                y--;
            }
            //North
            else if(dir == 'N') {
                y++;
            }
            //West
            else if(dir == 'W') {
                x--;
            }
            //East
            else {
                x++;
            }
        }

        int X2 = x*x;
        int Y2 = y*y;

        return (float)Math.sqrt(X2 + Y2);
    }


    public static void printReverse(String str) {
        String reverse = "";
        for(int i=str.length()-1; i>=0; i--) {
            reverse += str.charAt(i);
        }
        System.out.println(reverse);
    }


    public static void amazon(String str) {
        int count = 0;
        char newCh = ' ';
        char prevCh = ' ';
        for(int i=0; i<str.length(); i++) {
            for(int j=i; j<str.length(); j++) {
                if(str.charAt(i) == str.charAt(j)) {
                    newCh = str.charAt(i); 
                    count++;
                }
            }
            if(prevCh != newCh) {
                System.out.print(newCh + "" + count + " ");
                prevCh = newCh;
            }
            count = 0;
        }
    }

    public static void main(String[] args) {
        // String str = "noon";
        // System.out.println(isPalindrome(str));

        // String path = "WNEENESENNN";
        // System.out.println(getShortestPath(path));

        // printReverse("string");
        String str = "aaaaccbbd";
        amazon(str);
    }
}