package patterns.trees.bst;

public class ConvertBSTToGreaterTree {
    /*
     * Problem : Convert BST to Greater Tree
     * LeetCode : #538
     * Link:
     * https://leetcode.com/problems/convert-bst-to-greater-tree/
     * Pattern : Reverse Inorder Traversal (Running Sum)
     * Difficulty : Medium
     * Date Solved: 28-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * DFS in the order right -> node -> left, keeping a
     * running sum.
     * - Visit the right subtree first.
     * - Add the node's value to sum, then store sum in it.
     * - Visit the left subtree.
     *
     * Why It Works:
     * Reverse inorder visits a BST from largest to smallest,
     * so when we reach a node, sum already holds every value
     * greater than it.
     *
     * Example: root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
     *
     *   visit order : 8  7  6  5  4  3  2  1  0
     *   new value   : 8 15 21 26 30 33 35 36 36
     *
     * Result: [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
     *
     * Pattern Insight:
     * "Sum of all greater values" in a BST is the trigger for
     * reverse inorder.
     * Same problem as #1038.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static int sum;

    public static TreeNode convertBST(TreeNode root) {
        sum = 0; // reset for each tree
        dfs(root);
        return root;
    }

    private static void dfs(TreeNode root) {
        if (root == null)
            return;

        dfs(root.right);

        sum += root.val;
        root.val = sum;

        dfs(root.left);
    }

    // helper to print the tree in inorder
    private static void inorder(TreeNode root) {
        if (root == null)
            return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        TreeNode a = new TreeNode(4);
        a.left = new TreeNode(1);
        a.right = new TreeNode(6);
        a.left.left = new TreeNode(0);
        a.left.right = new TreeNode(2);
        a.left.right.right = new TreeNode(3);
        a.right.left = new TreeNode(5);
        a.right.right = new TreeNode(7);
        a.right.right.right = new TreeNode(8);

        inorder(convertBST(a)); // Expected: 36 36 35 33 30 26 21 15 8
        System.out.println();

        TreeNode b = new TreeNode(0);
        b.right = new TreeNode(1);

        inorder(convertBST(b)); // Expected: 1 1
        System.out.println();
    }
}
