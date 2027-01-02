package patterns.trees.binarytree.paths;

public class BinaryTreeMaximumPathSum {
    /*
     * Problem : Binary Tree Maximum Path Sum
     * LeetCode : #124
     * Link:
     * https://leetcode.com/problems/binary-tree-maximum-path-sum/
     * Pattern : Binary Tree DFS (Return One Branch, Update Global Best)
     * Difficulty : Hard
     * Date Solved: 27-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used one DFS where each call returns the best downward
     * path sum starting at that node.
     * - If root is null, return 0.
     * - Get the left and right gains, replacing a negative
     * gain with 0 (skip that side).
     * - Update maxSum with root.val + leftMax + rightMax
     * (path that turns at this node).
     * - Return root.val + the larger side to the parent.
     *
     * Why It Works:
     * Every path has exactly one highest node. At that node the
     * path is: the node, plus an optional branch going down the
     * left, plus an optional branch going down the right.
     * Checking this at every node covers all paths.
     * A parent can only extend ONE branch, because using both
     * children and then going up would visit this node twice.
     *
     * Example: root = [-10,9,20,null,null,15,7]
     *
     * -10 9 returns 9
     * / \ 15 returns 15, 7 returns 7
     * 9 20 20: 20+15+7 = 42 -> maxSum, returns 35
     * / \ -10: -10+9+35 = 34, not better
     * 15 7
     *
     * Result: 42
     *
     * Pattern Insight:
     * "Any path, need not pass through the root" is the trigger.
     * Key idea:
     * - What you RETURN (one branch) differs from what you
     * RECORD (both branches).
     * - Math.max(0, gain) drops branches that only reduce
     * the sum.
     * - Same shape as Diameter of Binary Tree (#543).
     *
     * Mistake I Made:
     * - (Fill in from your own attempts.)
     *
     * Edge Cases:
     * - All values negative: maxSum must start at
     * Integer.MIN_VALUE, not 0.
     * - Single node: the answer is its value.
     *
     * Time Complexity: O(n) // each node visited once
     * Space Complexity: O(h) // recursion depth = tree height
     */

    // Find the maximum sum of any non-empty path in the tree.

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static int maxSum;

    public static int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE; // reset for each tree
        calSum(root);
        return maxSum;
    }

    // returns the best path sum that starts at root and goes down one side
    private static int calSum(TreeNode root) {
        if (root == null)
            return 0;

        int leftMax = Math.max(0, calSum(root.left));
        int rightMax = Math.max(0, calSum(root.right));

        // path that turns at this node
        maxSum = Math.max(root.val + leftMax + rightMax, maxSum);

        // parent can continue through only one side
        return root.val + Math.max(leftMax, rightMax);
    }

    public static void main(String[] args) {
        TreeNode a = new TreeNode(1);
        a.left = new TreeNode(2);
        a.right = new TreeNode(3);

        TreeNode b = new TreeNode(-10);
        b.left = new TreeNode(9);
        b.right = new TreeNode(20);
        b.right.left = new TreeNode(15);
        b.right.right = new TreeNode(7);

        TreeNode c = new TreeNode(-3);

        System.out.println(maxPathSum(a)); // Expected: 6
        System.out.println(maxPathSum(b)); // Expected: 42
        System.out.println(maxPathSum(c)); // Expected: -3
    }
}