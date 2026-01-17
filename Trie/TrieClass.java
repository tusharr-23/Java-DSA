package Trie;

public class TrieClass {

    static class Node {
        Node children[] = new Node[26];  //a-z or A-Z (26 letters)
                                         /* If we include all characters of java then our size
                                            becomes 256 */
        boolean eow = false; //End Of Word

        Node() {
            for(int i=0; i<children.length; i++) {
                children[i] = null;  //Initialized all idx as null node
            }
        }
    }
    /*
        Initialized root -> we don't have any valid data in it and also endOfWord is false (by default)
        it only stores its children informaion, we start storing our word from the next level
    */
    public static Node root = new Node();  

                                    
    //Insert in Trie
    /*
        Already have a root
        We take a word and insert it letter by letter, we do level wise traversal and check at each 
        level whether this letter is exists or not.

            Basically 
            1. Find idx of our character in root's children array i.e. [char - 'a'] -> this expression 
               give an integer that is our idx of that particular letter.
            2. If NULL exists at that idx -- Node doesn't exist, we create/insert a new node at that idx
               in root's children array and store our letter,
               Otherewise there exists a valid node.
            3. Check for next letter (if not a last letter of word) at next level
               [Make curr node as root and check next letter in its children array (next level)].
            4. If our letter is a last letter of our word (word end condtion) then we store true in eow,
               Otherwise false(by default).
                
        We go upto L levels to insert a word/string
    */
    public static void insert(String word) { //TC = O(L), where L is length of longest word/string
        Node curr = root;
        //Do level wise traversal
        for(int level=0; level<word.length(); level++) { //all letters stores levelwise
            int idx = word.charAt(level) - 'a';  //find idx for curr letter
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx]; //for the next level my child node becomes root/curr node
                                       //and now we find on its children level
        }

        //word end
        curr.eow = true;
    }


    //Search in Trie
    /*
        1. Do level wise traversal and check letter by letter is our curr letter is exists or not
            i. If exists check for next letter (if not a last letter of word) at next level
               [Make curr node as root and check next letter in its children array (next level)].
            ii. If not then return false;
        2. If all letters exists and we reach at last letter of our word then check eow is true for 
           that letter or not
            i. If true then word exists (return true)
            ii. Otherwise not exists (return false)
    */
    public static boolean search(String key) { //TC = O(L), where L is length of the key
        Node curr = root;
        //Do level wise traversal
        for(int level=0; level<key.length(); level++) { 
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null) {  //check our curr letter is exists or not
                return false;
            }
            curr = curr.children[idx];
        }

        //word end
        return curr.eow == true; //check whether the letter stored in curr node is the last letter of our key
    }

    //Word Break Problem
    /*
        Approach we use here is substring
        for a given key we divide it in all possible substring and check whether this string exists
        in my word array or not
        check for some part and make recursive call for the left part
        return true if all partitions give true otherwise false

        1. Create a trie from my string (word [])
        2. Check for all possibles substrings
           i. call search func for substring to check in tree
           ii. make recursive call for the left part
    */
    public static boolean wordBreak(String key) { //TC = O(L), where L is length of the key
        if(key.length() == 0) { //our whole key is a single word in array
            return true;
        }
        for(int i=1; i<=key.length(); i++) { /* substring(begin idx, last idx) -- to avoid error we start 
                                                form 1 till <= length rather than 0 to < length */
            if(search(key.substring(0, i)) && wordBreak(key.substring(i))) { 
                //substring -- 0 to i (search) & recursive call -- i to last
                return true;
            }
        }

        return false;  //key not found
    }


    //Prefix Problem
    /*
        Approach - 
                   1. Create a freq variable to track which letter is come how much time
                      i. Create new freq variable in our node class
                      (jitne node ki branch utne he word form hoge i.e. freq is equal to branch)
                      while inserting (insert function) -
                        a. If new node then freq = 1 (by default)
                        b. else already exists then do freq++

                    2. Create a trie
                    Initialized root -> we don't have any valid data in it and also endOfWord is false(by default)
                                       with invalid freq (-1)

                    3. Search prefix for a word until curr letter freq is not equal to 1
                       from root node to the node where freq is 1 while traversing that is our ans
                       aur baha tak maine root se leker us node tak jitne bhi string ko traverse kiya hai
                       utne string hamara ans hai   
    */

    //Modified Node Class for Prefix Problem Qs
    /*
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
        int freq;

        public Node() {
            for(int i=0; i<children.length; i++) {
                children[i] = null;
            }
            freq = 1;
        }
    }
    static Node root = new Node();
    */

    //Modified Insert Function for Prefix Problem Qs
    /*
    public static void insert(String word) {
        Node curr = root;
        for(int i=0; i<word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].freq++;
            }

            curr = curr.children[idx];
        }

        curr.eow = true;
    }
    */

    /* 
    public static void findPrefix(Node root, String ans) { //TC = O(L), where L is length of longest word
        if(root == null) {
            return;
        }
        if(root.freq == 1) {
            System.out.println(ans);
            return;
        }

        for(int i=0; i<root.children.length; i++) {
            if(root.children[i] != null) {
                findPrefix(root.children[i], ans+(char)(i+'a'));
            }
        }
    }
    */

    //startsWith Problem
    /*
        Approach - Similiar to the search function but here it is not mandatory that last letter of our 
                   prefix is true (So we don't check eow condtion here).
                   (Prefix is a starting part of a word -- not necessary word end or not)
    */
    public static boolean startsWith(String prefix) { //TC = O(L), where L is length of the prefix
        Node curr = root;

        for(int i=0; i<prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if(curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }

        return true;
    }

    //Count Unique Substrings
    /*
        By putting two cuts(at start and end), we form a substring for a string
        when we start putting cuts from end then all the substrings obtained is the prefix of our string
        Similiarly, when we start putting cuts from first then all the substrings obtained is the suffix
        of our string
        We can say Substring is called 
         i. all prefix of all suffix 
         ii. all suffix of all prefix
        By using i or ii we find all possible substrings of a string. 
        For all **unique substrings we can find
         i. all unique prefix of all suffix, or
         ii. all unique suffix of all prefix

        Approach - Here we use option - i. all unique prefix of all suffix
                   Why we use TRIE in this Qs because they also called prefix tree - stores prefix uniquely
                   (it stores common letters only once)
                   **Unique Prefix = Count of Nodes of TRIE

                   1. Find all suffix of given string 
                   2. Create TRIE and insert all suffix in it
                   3. Count nodes of TRIE
                      (count of nodes = unique prefix = unique substrings)
                      count func same rahega as binary tree lakin :- 
                      BT ma fix tha ki max two child ho sakte hai (left or right)
                      But yaha 26 children hai to ham unko call lagane k lie loop chalaye ge -- lakin call sirf
                      not null nodes k liye he lagegi(check condition here) 
    */
    public static int countNodes(Node root) {
        if(root == null) {
            return 0;
        }
        int count = 0;
        for(int i=0; i<26; i++) {
            if(root.children[i] != null) {
                count += countNodes(root.children[i]);
            }
        }

        return count+1;
    }
    public static void uniqueSubstrings(String str) {
        for(int i=0; i<str.length(); i++) { //find all suffix and insert them in a TRIE
            insert(str.substring(i));       //substring(suffix) = i to last idx
        }
        //Count nodes of TRIE (unique substrings)
        System.out.println(countNodes(root));
    }

    //Longest Word with all Prefixes
    /*
        Find the longest string in words such that every prefix of it is also in words
        words = ["a", "banana", "app", "appl", "ap", "apply", "apple"]
        Here we have two longest string i.e. "apply" and "apple" 
        If we have such a situation then our answer is that who is smaller lexicographically 
        (which comes first in this order). So, our ans = "apple"

        In this question we have three possible cases for answer -
         i. Single string -> single answer 
            (Ex- words = ["a", "banana", "app", "appl", "ap", "apply"])
         ii. Multiple Strings -> lexicographic small 
            (Ex - words = ["a", "banana", "app", "appl", "ap", "apply", "apple"])
         iii. Doesn't exists -> "" 
            (Ex - words = ["ab", "ac", "ad"])

        Approach - find word that exists in my array and also all its prefixes
                    (if upper cond is TRUE then sare k sare letters par eof kii value true hogi)
                    agar kisi word ke sare prefix array ma exist karte hai to bo individual words hai,
                    to unke last character par eof ki value true hogi (to matlab uss word k har letter
                    par eof ki value true hogi)
                    **LOGIC -- Hame longest word find karna hai apne TRIE k andar se aur bo word aisa hona chahiye
                               jisme sare k sare characters ma eof ki value true hone chahiye

                    1. Make a temp string and do levelwise traverse and check for every root ki mere aise kitne
                        children hai jinke eof true hai
                        we want such a child who is
                         i. Not equal to null
                         ii. EOW is true
                        We add only this type of childrens in temp

                        -- when do backtrack we remove that letter form temp

                    2. Make a finalAns string -- jaise he temp k andar aise string aa jaye jo finalAns se badi
                        ho to ham final ans ko update kr dege
                        lexicographically -- TRIE ma ham child par lexicographic order ma he jate hai loop going from 'a' - 'z',
                                             iss liye agar kisi two strings ki length barabar hui to hamare finalAns ma pahale 
                                             se he lexicographically smaller string he hogi, so that is why we only update our 
                                             finalAns when it is smaller then temp

                            our loop run 0-25 --> 'a'-'z' : so if same length to uska lexicographically smaller jo combination
                            hoga (ya alphabetically smaller string hogi) usko ham already cover kar chuke hoge aur uski same
                            length baad ma mlite hai to bo update nahi hoga

                            **Agar hamse lexicographically larger pucha jaye to uske liye ham loop reverse kar dege
                              i.e. 26-0 --> 'z'-'a'
    */
    public static String ans = "";
    public static void longestWord(Node root, StringBuilder temp) {
        if(root == null) { 
            return;
        }
        for(int i=0; i<26; i++) { 
            if(root.children[i] != null && root.children[i].eow == true) {
            temp.append((char)(i+'a'));  //add char to our temp
                if(temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1); //Backtrack step
            }
        }
    }

    public static void main(String[] args) {
        // String words[] = {"the", "there", "their", "any", "thee"};
        // for(int i=0; i<words.length; i++) {
        //     insert(words[i]);
        // }

        // System.out.println(search("any"));
        // System.out.println(search("an"));

        // String arr[] = {"i", "like", "sam", "samsung", "mobile", "ice"};
        // //Create a tree
        // for(int i=0; i<arr.length; i++) {
        //     insert(arr[i]);
        // }
        // String key = "i";
        // System.out.println(wordBreak(key));

        // String arr[] = {"zebra", "dog", "duck", "dove"};
        // root.freq = -1;
        // for(int i=0; i<arr.length; i++) {
        //     insert2(arr[i]);
        // }
        // findPrefix(root, "");

        // String arr[] = {"apple", "app", "mango", "man", "woman"};
        // for(int i=0; i<arr.length; i++) {
        //     insert(arr[i]);
        // }
        // String prefix = "moon";
        // System.out.println(startsWith(prefix));

        // String str = "ababa";
        // uniqueSubstrings(str);

        // String words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        // for(int i=0; i<words.length; i++) {
        //     insert(words[i]);
        // }
        // longestWord(root, new StringBuilder(""));
        // System.out.println(ans);
    }
}
