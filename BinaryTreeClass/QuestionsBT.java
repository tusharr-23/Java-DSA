package BinaryTreeClass;

import java.util.*;

public class QuestionsBT {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static String helper(TreeNode root, Map<String, Integer> map, List<TreeNode> ans) {
        if(root == null) {
            return "$";
        }
        String left = helper(root.left, map, ans);
        String right = helper(root.right, map, ans);
        String str = left + "," + right + "," + root.val;

        map.put(str, map.getOrDefault(str, 0) + 1);
        if(map.get(str) == 2) {
            ans.add(root);
        }
        return str;
    }

    public static List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> ans = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        helper(root, map, ans);
        return ans;
    }


    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) {
            return false;
        }
        //create 2 stacks for the path and sums
        Stack<TreeNode> path = new Stack<>();
        Stack<Integer> sumPath = new Stack<>();

        path.push(root);
        sumPath.push(root.val);

        while(!path.isEmpty()) {
            TreeNode temp = path.pop();
            int tempVal = sumPath.pop();

            //if a child node and we find the sum total, return true
            if(temp.left == null && temp.right == null && tempVal == targetSum) {
                return true;
            }
            if(temp.right != null) {
                path.push(temp.right);
                sumPath.push(temp.right.val + tempVal);
            }
            if(temp.left != null) {
                path.push(temp.left);
                sumPath.push(temp.left.val + tempVal);
            }
        }
        return false;
    }


    public static void main(String[] args) {
        // TreeNode root = new TreeNode(2);
        // root.left = new TreeNode(1);
        // root.right = new TreeNode(1);

        // List<TreeNode> ans = findDuplicateSubtrees(root);
        // for(int i=0; i<ans.size(); i++) {
        //     System.out.print(ans.get(i).val + " ");
        // }
    }
}