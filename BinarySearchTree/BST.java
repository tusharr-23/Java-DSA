package BinarySearchTree;

import java.util.*;

public class BST {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    //Insert into BST
    public static Node insert(Node root, int val) {
        if(root == null) {
            root = new Node(val);
            return root;
        }
        if(root.data > val) {
            //Left Subtree
            root.left = insert(root.left, val);
        } else {
            //Right Subtree
            root.right = insert(root.right, val);
        }
        return root;
    }

    //Search BST
    public static boolean search(Node root, int key) {
        if(root == null) {
            return false;
        }
        if(key == root.data) {
            return true;
        }
        else if(key < root.data) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    //Delete N Node in BST
    public static Node findInOrderSuccessor(Node root) {
        while(root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static Node delete(Node root, int val) {
        if(root.data < val) {
            root.right = delete(root.right, val);
        } else if(root.data > val) {
            root.left = delete(root.left, val);
        } else {
            //Case 1: No Child
            if(root.left == null && root.right == null) {
                return null;
            }
            //Case 2: One Child
            if(root.left == null) {
                return root.right;
            } else if(root.right == null) {
                return root.left;
            }
            //Case 3: Two Children
            Node IS = findInOrderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }

    //Print In Range
    public static void printInRange(Node root, int k1, int k2) {
        if(root == null) {
            return;
        }
        //Case 1: k1 <= root <= k2 --> left and right both
        if(root.data >= k1 && root.data <= k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRange(root.right, k1, k2);
        }
        //Case 2: root > k2 --> right
        else if(root.data > k2) {
            printInRange(root.right, k1, k2);
        }
        //Case 3: root < k1 --> left
        else {
            printInRange(root.left, k1, k2);
        }
    }

    //Validate BST
    public static boolean isValidBST(Node root, Node min, Node max) {
        if(root == null) {
            return true;
        }
        if(min != null && root.data <= min.data) {
            return false;
        } else if(max != null && root.data >= max.data) {
            return false;
        } 
        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    //Mirror a BST
    public static Node createMirror(Node root) {
        if(root == null) {
            return null;
        }
        Node leftMirror = createMirror(root.left);
        Node rightMirror = createMirror(root.right);

        root.left = rightMirror;
        root.right = leftMirror;

        return root;
    }

    //Sorted Array To Balance BST
    public static Node createBST(ArrayList<Integer> arr, int st, int end) {
        if(st > end) {
            return null;
        }
        int mid = (st+end)/2;
        Node root = new Node(arr.get(mid));
        root.left = createBST(arr, st, mid-1);
        root.right = createBST(arr, mid+1, end);
        return root;
    }

    //Convert BST to Balanced BST
    /*
     Step 1 -- First find the inorder sequence of given BST and store in ArrayList
     Step 2 -- Using this sequence create Balanced BST simillar to the previous question
    */

    //Size of a Largest BST
    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;
        public Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    static int maxBST = 0;

    public static Info largestBST(Node root) {
        if(root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);

        int size = leftInfo.size+rightInfo.size+1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

        if(root.data <= leftInfo.max || root.data >= rightInfo.min) {
            return new Info(false, size, min, max);
        }
        if(leftInfo.isBST && rightInfo.isBST) {
            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);
    }

    //Merge Two BSTs
    public static void getInorder(Node root, ArrayList<Integer> inorder) {
        if(root == null) {
            return;
        }
        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder);
    }

    public static Node mergeBSTs(Node r1, Node r2) {
        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(r1, arr1);

        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(r2, arr2);

        ArrayList<Integer> finalArr = new ArrayList<>();
        int i=0, j=0;
        while(i<arr1.size() && j<arr2.size()) {
            if(arr1.get(i) < arr2.get(j)) {
                finalArr.add(arr1.get(i));
                i++;
            } else {
                finalArr.add(arr2.get(j));
                j++;
            }
        }
        while(i<arr1.size()) {
            finalArr.add(arr1.get(i));
            i++;
        } 
        while(j<arr2.size()) {
            finalArr.add(arr2.get(j));
            j++;
        }

        return createBST(finalArr, 0, finalArr.size()-1);
    }

    //Range Sum of BST
    public static int rangeSum(Node root, int L, int R) {
        if(root == null || root.data == L || root.data == R) {
            return 0;
        }
        if(root.data < L && root.data < R) {
            return root.data + rangeSum(root.right, L, R);
        } else if(root.data > L && root.data > R) {
            return root.data + rangeSum(root.left, L, R);
        } else {
            return root.data+rangeSum(root.left, L, R)+rangeSum(root.right, L, R);
        }
    }

    //Find the closest element in Binary Search Tree
    public static class Data{
        int diff;
        int n;

        public Data(int diff, int n) {
            this.diff = diff;
            this.n = n;
        }
    }

    public static Data info;

    public static void closestEle(Node root, int k) {
        if(root == null) {
            return;
        }
        if(root.data == k) {
            info.diff = 0;
            info.n = root.data;
            return;
        } else if(info.diff > Math.abs(root.data-k)) {
            info.diff = Math.abs(root.data-k);
            info.n = root.data;
        }

        if(k < root.data) {
            closestEle(root.left, k);
        } else {
            closestEle(root.right, k);
        }
    }

    //Find k-th smallest element in BST
    /*
     Approach I -- Calculate inorder then sort the array and return the kth element
     
     Approach II -- Make a count variable (global) and we do inorder traversal (because it give sorted sequence)
                    in the tree and increase the count after visiting each node and at a point when count is equal 
                    to the k then we are standing on the kth smallest node (we found the required node), so we 
                    return that particular node
    */

    static int count = 0;
    static int ans = Integer.MIN_VALUE;
    public static int kthSmallest(Node root, int k) {
        findKth(root, k);
        return ans;
    }
    public static void findKth(Node root, int k) {
        if(root == null) {
            return;
        }
        findKth(root.left, k);
        count++;
        if(count == k) {
            ans = root.data;
            return;
        }
        findKth(root.right, k);
    }

    //Minimum Absolute Difference in BST
    /*
     Approach I -- Calculate inorder then sort the array and calculate differrence between two adjacent
                   element and return minimum from them (because in sorted array min difference will always
                   come in adjacent elements)
    */
    /*
     Approach II -- Make two global variables i.e. 1st -- prev (previous element which we visited -- initialized
                    with -1) and 2nd -- ans (min value) and do the in order treversal -- when root traverse itself
                    the we check prev != -1 (because if root is equal to -1 then this is the condition for first 
                    element, we don't visit any node till now, so in this case we don't calculate min diff -- we 
                    simply update the value of prev with root data in this case).
                    If this condition gives true then we try to find min abs diff 
                    i.e. ans = Math.min(ans, root.data-prev)
    */
    static int prev = -1;
    static int res = Integer.MAX_VALUE;

    public static int minAbsDiff(Node root) {
        if(root == null) return res;
        minAbsDiff(root.left);
        if(prev != -1) {
            res = Math.min(res, root.data-prev);
        }
        prev = root.data;
        minAbsDiff(root.right);

        return res;
    }


// Two Sum BSTs -- Assignment Qs4
// Given a BST, transform it into a greater sum tree where each node contains sum of all nodes
// greater than that node

    static Node root1;
    static Node root2;
    static int countPairs(Node root1, Node root2, int x){
        if (root1 == null || root2 == null) {
            return 0;
        }
        Stack<Node> st1 = new Stack<>();
        Stack<Node> st2 = new Stack<>();
        Node top1, top2;
        int count = 0;
        while (true) {
            //Push all nodes of first tree in stack (root1)
            while (root1 != null) {
                st1.push(root1);
                root1 = root1.left;
            }
            //Push all nodes of second tree in stack (root2)
            while (root2 != null) {
                st2.push(root2);
                root2 = root2.right;
            }
            //If any one stack is empty then we cannot form pairs 
            if(st1.empty() || st2.empty()) { 
                break;
            }
            top1 = st1.peek();
            top2 = st2.peek();
            if ((top1.data + top2.data) == x) {
                count++;
                st1.pop();
                st2.pop();
                root1 = top1.right;
                root2 = top2.left;
            }
            else if ((top1.data + top2.data) < x) {
                st1.pop();
                root1 = top1.right;
            }
            else {
                st2.pop();
                root2 = top2.left;
            }
        }
        return count;
    }


    public static void inOrder(Node root) {
        if(root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static void preOrder(Node root) {
        if(root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String args[]) {
        // int values[] = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        // Node root = null; //first create a root with null value
        // for(int i=0; i<values.length; i++) {
        //     root = insert(root, values[i]);
        // }

        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.right = new Node(11);
        root.right.right = new Node(20);

        Node r1 = new Node(2);
        r1.left = new Node(1);
        r1.right = new Node(4);

        Node r2 = new Node(9);
        r2.left = new Node(3);
        r2.right = new Node(12);

        info = new Data(Integer.MAX_VALUE, -1);

       System.out.println(minAbsDiff(root));
       

    }
}