package patterns.trees.bst;

public class LowestCommonAncestorOfBST {
    /*
     * Problem : Lowest Common Ancestor of a Binary Search Tree
     * LeetCode : #235
     * Link:
     * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
     * Pattern : BST DFS (Follow the Split Point)
     * Difficulty : Medium
     * Date Solved: 28-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used the BST ordering to choose a single side.
     * - If both p and q are smaller than root, go left.
     * - If both are larger, go right.
     * - Otherwise root is the answer.
     *
     * Why It Works:
     * The first node where p and q are not on the same side is
     * the lowest node above both. That includes the case where
     * the node itself is p or q.
     *
     * Example: root = [6,2,8,0,4,7,9,null,null,3,5]
     *
     *            6
     *          /   \
     *         2     8       p = 3, q = 5
     *        / \   / \      6: both smaller -> left
     *       0   4 7   9     2: both larger  -> right
     *          / \          4: split -> answer
     *         3   5
     *
     * Result: 4
     *
     * Pattern Insight:
     * In a BST, compare values to decide the direction, so
     * there is no need to search both sides like #236.
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Time Complexity: O(h) // one path from the root
     * Space Complexity: O(h) // recursion depth
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null)
            return null;

        if (root.val > p.val && root.val > q.val)
            return lowestCommonAncestor(root.left, p, q);
        if (root.val < p.val && root.val < q.val)
            return lowestCommonAncestor(root.right, p, q);

        return root;
    }

    public static void main(String[] args) {
        TreeNode n6 = new TreeNode(6);
        TreeNode n2 = new TreeNode(2);
        TreeNode n8 = new TreeNode(8);
        TreeNode n0 = new TreeNode(0);
        TreeNode n4 = new TreeNode(4);
        TreeNode n7 = new TreeNode(7);
        TreeNode n9 = new TreeNode(9);
        TreeNode n3 = new TreeNode(3);
        TreeNode n5 = new TreeNode(5);

        n6.left = n2;
        n6.right = n8;
        n2.left = n0;
        n2.right = n4;
        n8.left = n7;
        n8.right = n9;
        n4.left = n3;
        n4.right = n5;

        System.out.println(lowestCommonAncestor(n6, n2, n8).val); // Expected: 6
        System.out.println(lowestCommonAncestor(n6, n2, n4).val); // Expected: 2
        System.out.println(lowestCommonAncestor(n6, n3, n5).val); // Expected: 4
    }
}
