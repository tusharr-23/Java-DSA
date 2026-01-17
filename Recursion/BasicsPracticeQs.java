package Recursion;

public class BasicsPracticeQs {

    public static void subsequence(String str, int idx, String newStr) {
        //base case
        if(idx == str.length()) {
            // if(newStr.length() != 0) {
            //     if(newStr.charAt(0) == newStr.charAt(newStr.length()-1)) {
                    System.out.println(newStr);
            //     }    
            // }
            return;
        }
        char currChar = str.charAt(idx);
        //not picked
        subsequence(str, idx+1, newStr);
        //picked
        subsequence(str, idx+1, newStr+currChar);
        
    }   

    public static void main(String[] args) {
        String str = "aba";
        // subsequence(str, 0, "");
        String newStr = "";
        for(int i=0; i<str.length(); i++) {
            for(int j=i; j<str.length(); j++) {
                for(int k=i; k<=j; k++) {
                    newStr += str.charAt(k); 
                }
                if(newStr.charAt(0) == newStr.charAt(newStr.length()-1)) {
                    System.out.println(newStr);
                }   
                newStr = "";
            }
        }
    }
}