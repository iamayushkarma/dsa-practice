package patterns.trees.binarytree.properties;

public class SymmetricTree {
    /*-
     * Problem : Symmetric Tree
     * LeetCode : #101
     * Link:
     * https://leetcode.com/problems/symmetric-tree/
     * Pattern : DFS (Recursive Mirror Comparison)
     * Difficulty : Easy
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Check whether the left and right subtrees are mirror
     * images of each other.
     * - If root is null, return true.
     * - Compare the left and right subtrees recursively.
     * - Check whether corresponding mirror nodes have equal
     *   values.
     * - Compare left.left with right.right.
     * - Compare left.right with right.left.
     *
     * Why It Works:
     * A symmetric tree is a mirror image around its center.
     * Therefore, corresponding nodes must have equal values
     * and their opposite children must also be mirrors.
     *
     * Dry Run for [1,2,2,3,4,4,3]:
     *
     *           1
     *         /   
     *        2     2
     *       / \   / 
     *      3   4 4   3
     *
     * Comparison:
     *
     * node1    node2    Result
     * 2        2        true
     * 3        3        true
     * 4        4        true
     * null     null     true
     *
     * Result: true
     *
     * Pattern Insight:
     * This is recursive DFS (Mirror Comparison).
     * Key idea:
     * - Compare opposite children instead of matching
     *   left with left and right with right.
     * - node1.left  == node2.right
     * - node1.right == node2.left
     * - No tree modification or inversion is required.
     *
     * Related Problems:
     * - #100 Same Tree: Compare corresponding children.
     * - #226 Invert Binary Tree: Swap left and right children.
     * - #572 Subtree of Another Tree: Reuse same-tree logic.
     *
     * Mistake I Made:
     * - Initially tried inverting the right subtree and
     *   comparing it with the left subtree.
     * - This unnecessarily modifies the original tree.
     * - Better approach: Directly compare mirror nodes
     *   using opposite recursive calls.
     *
     * Time Complexity: O(n) // each node is visited at most once
     * Space Complexity: O(h) // recursion stack, O(n) worst case
     */

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Check whether the binary tree is symmetric.

    public static boolean isSymmetric(TreeNode root) {
        // base case: empty tree
        if (root == null)
            return true;

        return isMirror(root.left, root.right);
    }

    // Compare two subtrees as mirror images.

    private static boolean isMirror(TreeNode node1, TreeNode node2) {

        // both nodes are null
        if (node1 == null && node2 == null)
            return true;

        // only one node is null
        if (node1 == null || node2 == null)
            return false;

        // compare values and opposite subtrees
        return node1.val == node2.val
                && isMirror(node1.left, node2.right)
                && isMirror(node1.right, node2.left);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                new TreeNode(2, new TreeNode(4), new TreeNode(3)));

        System.out.println(isSymmetric(root));
        // Expected: true
    }
}