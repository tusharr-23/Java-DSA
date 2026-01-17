package BinaryTreeClass;

import java.util.*;

public class BinaryTreeB {

    static class Node {  // Creating Node
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;
        // Build Tree Preorder  --- O(n)
        public static Node buildTree(int nodes[]) {
            idx++;
            if(nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;  // root
        }

        // Tree Traversal - Preorder  --- O(n)
        public static void preorder(Node root) {
            if(root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }

        // Tree Traversal - Inorder  --- O(n)
        public static void inorder(Node root) {
            if(root == null) {
                return;
            }
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }

        // Tree Traversal - Postorder  --- O(n)
        public static void postorder(Node root) {
            if(root == null) {
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }

        // Level Order Traversal  --- O(n)
        public static void levelOrder(Node root) {
            if(root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while(!q.isEmpty()) {
                Node currNode = q.remove();
                if(currNode == null) {
                    System.out.println();
                    if(q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }

        // ------------------------------------------------------------------------------------------------------------------------------------------- //
        // Height of a Tree
        public static int height(Node root) {
            if(root == null) {
                return 0;
            }
            // left child height
            int lh = height(root.left);
            // right child height
            int rh = height(root.right);
            return Math.max(lh, rh) + 1;
        }

        // Count of Nodes
        public static int count(Node root) {
            if(root == null) {
                return 0;
            }
            int leftCount = count(root.left);
            int rightCount = count(root.right);
            return leftCount + rightCount + 1;
        }

        // Sum of Nodes
        static int nodeSum = 0;
        public static int sum(Node root) {
            if(root == null) {
                return 0;
            }
            sum(root.left);
            sum(root.right);
            nodeSum += root.data;

            return nodeSum;
        }
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Diameter of tree

    // Approach - I
    public static int height(Node root) {
        if(root == null) {
            return 0;
        }
        // left child height
        int lh = height(root.left);
        // right child height
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }
    // public static int diameter(Node root) {
    //     if(root == null) {
    //         return 0;
    //     }
    //     int leftDiam = diameter(root.left);
    //     int leftHt = height(root.left);

    //     int rightDiam = diameter(root.right);
    //     int rightHt = height(root.right);

    //     int selfDiam = leftHt + rightHt + 1;

    //     return Math.max(selfDiam, Math.max(rightDiam, leftDiam));
    // }


    // Approach - II
    // static class Info {
    //     int diam;
    //     int ht;

    //     public Info(int diam, int ht) {
    //         this.diam = diam;
    //         this.ht = ht;
    //     }
    // }
    // public static Info diameter(Node root) {
    //     if(root == null) {
    //         return new Info(0, 0);
    //     }
    //     Info leftInfo = diameter(root.left);
    //     Info rightInfo = diameter(root.right);

    //     int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
    //     int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

    //     return new Info(diam, ht);
    // }


    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Subtree of a Tree
    public static boolean isIdentical(Node node, Node subroot) {
        if(node == null && subroot == null) {
            return true;
        } else if(node == null || subroot == null || node.data != subroot.data) {
            return false;
        }
        if(!isIdentical(node.left, subroot.left)) {
            return false;
        }
        if(!isIdentical(node.right, subroot.right)) {
            return false;
        }
        return true;
    }
    public static boolean isSubtree(Node root, Node subroot) {
        if(root == null) {
            return false;
        }
        if(root.data == subroot.data) {
            if(isIdentical(root, subroot)) {
                return true;
            }
        }
        return (isSubtree(root.left, subroot) || isSubtree(root.right, subroot));
    }


    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Top view of a Binary Tree
    static class Info {
        Node node;
        int hd;
        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topView(Node root) {
        // Level order
        Queue<Info> q = new LinkedList<>(); 
        HashMap<Integer, Node> map = new HashMap<>();

        int min = 0, max = 0;
        q.add(new Info(root, 0));
        q.add(null);

        while(!q.isEmpty()) {
            Info curr = q.remove();
            if(curr == null) {
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if(!map.containsKey(curr.hd)) {
                    // first time hd is occurring
                    map.put(curr.hd, curr.node);
                }
                if(curr.node.left != null) {
                    q.add(new Info(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }
                if(curr.node.right != null) {
                    q.add(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }
        }
        for(int i=min; i<=max; i++) {
            System.out.print(map.get(i).data + " ");
        }
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Kth Level of a Tree
    //Approach - I (Preorder) //O(n)
    public static void KLevel(Node root, int level, int k) {
        if(root == null) {
            return;
        }
        if(level == k) {
            System.out.print(root.data + " ");
            return; //Because we don't need to check further upper (if we found answer here, upper level is invalid)
        }
        KLevel(root.left, level+1, k);
        KLevel(root.right, level+1, k);
    }

    //Approach - II (Level Order) //O(n)
    public static void KLevel(Node root, int k) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int level = 1;

        while(!q.isEmpty()) {
            Node currNode = q.remove();
            if(currNode == null) {
                level++;
                //if we just completed level k, stop
                if(level > k) {
                    break;
                }
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if(level == k) {
                System.out.print(currNode.data + " ");
            }
                if(currNode.left != null) {
                    q.add(currNode.left);
                }
                if(currNode.right != null) {
                    q.add(currNode.right);
                }
            }    
        }
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Lowest Common Ancestor
    //Approach - I

    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if(root == null) {
            return false;
        }
        path.add(root);
        if(root.data == n) {
            return true;
        }
        boolean leftFound = getPath(root.left, n, path);
        boolean rightFound = getPath(root.right, n, path);

        if(leftFound || rightFound) {
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }

    public static Node lca2(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i=0; 
        for(; i<path1.size() && i<path2.size(); i++) {
            if(path1.get(i) != path2.get(i)) {
                break;
            }
        }

        return path1.get(i-1);  //This is the lca (Lowest Common Ancestor)
    }

    //Approach - II
    public static Node lca(Node root, int n1, int n2) {
        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = lca(root.left, n1, n2);
        Node rightLca = lca(root.right, n1, n2);

        //leftLca = valid val and rightLca = null 
        if(rightLca == null) {
            return leftLca;
        }
        //leftLca = null and rightLca = valid val 
        if(leftLca == null) {
            return rightLca;
        }

        //rightLca and leftLca both are valid val
        return root;
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Min Distance Between Nodes
    public static int lcaDist(Node root, int n) {
        if(root == null) {
            return -1;
        }
        
        if(root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1) {
            return -1;
        }
        if(leftDist == -1) {
            return rightDist+1;
        } else {
            return leftDist+1;
        }
    }

    public static int minDist(Node root, int n1, int n2) {
        Node lca = lca(root, n1, n2);

        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1+dist2;
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Kth Ancestor of Node
    public static int KAncestor(Node root, int n, int k) {
        if(root == null) {
            return -1;
        }
        if(root.data == n) {
            return 0;
        }
        int leftDist = KAncestor(root.left, n, k);
        int rightDist = KAncestor(root.right, n, k);

        if(leftDist == -1 && rightDist == -1) { //This is not an ancestor of our node
            return -1;
        }

        int max = Math.max(leftDist, rightDist);

        if(max+1 == k) {
            System.out.println(root.data);
        }

        return max+1;
    }

    // ------------------------------------------------------------------------------------------------------------------------------------------- //
    // Transform to the Sum Tree
    public static int transform(Node root) {
        if(root == null) {
            return 0;
        }

        int data = root.data;

        int leftChild = transform(root.left);
        int rightChild = transform(root.right);

        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + leftChild + newRight + rightChild;

        return data;
    }



    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        /*
                        1
                       / \ 
                     2     3
                    / \   / \
                   4   5 n   6
         */
 
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        // System.out.println(root.data);

        // tree.preorder(root);
        // tree.inorder(root);
        // tree.postorder(root);

        // tree.levelOrder(root);

        // System.out.println(tree.height(root));

        // System.out.println(tree.count(root));

        // System.out.println(tree.sum(root));

        // System.out.println(diameter(root));

        // System.out.println(diameter(root).diam);

        // Node subroot = new Node(2);
        // subroot.left = new Node(4);
        // subroot.right = new Node(5);
        // System.out.println(isSubtree(root, subroot));

        transform(root);
        tree.preorder(root);
    }
}