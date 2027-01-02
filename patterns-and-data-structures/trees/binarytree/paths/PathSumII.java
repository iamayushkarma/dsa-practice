package patterns.trees.binarytree.paths;

import java.util.ArrayList;
import java.util.List;

public class PathSumII {
    /*
     * Problem : Path Sum II
     * LeetCode : #113
     * Link:
     * https://leetcode.com/problems/path-sum-ii/
     * Pattern : Binary Tree DFS + Backtracking
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Used DFS with a running sum and a path list.
     * - At each node, add its value to curr and to sum.
     * - If the node is a leaf (no left, no right) and
     * sum == targetSum, save a copy of curr.
     * - Recurse into the left and right children.
     * - Backtrack: remove the last element from curr so the
     * parent can try its other child with a clean path.
     *
     * Why It Works:
     * Every root-to-leaf path is visited exactly once, and
     * curr always holds the path from the root to the current
     * node. Checking the sum only at leaves makes sure partial
     * paths are never saved. Removing the node on the way back
     * restores curr, so sibling branches don't see each
     * other's values.
     *
     * Example: root = [5, 4, 8], targetSum = 9
     *
     * 5 curr=[5] sum=5
     * / \
     * 4 8
     * curr=[5,4] curr=[5,8]
     * sum=9 ✅ sum=13 ✗
     * (leaf, == 9) (leaf, != 9)
     *
     * Result: [[5, 4]]
     *
     * Pattern Insight:
     * Tree DFS + choose / explore / un-choose.
     * Key idea:
     * - Same backtracking template as Subsets / Combinations,
     * but the choices are the left and right children.
     * - The path must end at a LEAF, so check both children
     * are null before comparing the sum.
     * - Don't prune on sum > targetSum: node values can be
     * negative, so the sum can come back down.
     * - Don't return after saving: the backtrack line must
     * always run. (A leaf has no children, so falling
     * through is harmless.)
     * - Add the node's value at the TOP of the function, so
     * the recursive calls pass sum unchanged.
     *
     * Mistake I Made:
     * - Saved an answer at any node where sum == targetSum,
     * not only at leaves.
     * - Never added the root's value to sum, and later counted
     * child values twice.
     * - Returned early on sum > targetSum, which breaks with
     * negative values.
     * - Forgot to backtrack (curr.remove), and early returns
     * skipped it.
     * - Wrote curr.length() instead of curr.size().
     * - Checked root == null after the null return, so the
     * leaf condition could never be true.
     *
     * Time Complexity: O(n^2) // n nodes, copying a path of length up to n at each
     * leaf
     * Space Complexity: O(h) // recursion depth = tree height (output not counted)
     */

    // Find all root-to-leaf paths whose values add up to targetSum.

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        calculatePath(root, 0, targetSum, curr, result);

        return result;
    }

    private static void calculatePath(TreeNode root, int sum, int targetSum,
            List<Integer> curr, List<List<Integer>> result) {
        // base case: empty node
        if (root == null)
            return;

        // choose
        curr.add(root.val);
        sum += root.val;

        // leaf with the right sum: save the path
        if (root.left == null && root.right == null && sum == targetSum) {
            result.add(new ArrayList<>(curr));
        }

        // explore
        if (root.left != null)
            calculatePath(root.left, sum, targetSum, curr, result);
        if (root.right != null)
            calculatePath(root.right, sum, targetSum, curr, result);

        // backtrack
        curr.remove(curr.size() - 1);
    }

    public static void main(String[] args) {
        // 5
        // / \
        // 4 8
        // / / \
        // 11 13 4
        // / \ / \
        // 7 2 5 1
        TreeNode root = new TreeNode(5,
                new TreeNode(4,
                        new TreeNode(11, new TreeNode(7), new TreeNode(2)),
                        null),
                new TreeNode(8,
                        new TreeNode(13),
                        new TreeNode(4, new TreeNode(5), new TreeNode(1))));

        System.out.println(pathSum(root, 22));
        // Expected: [[5,4,11,2],[5,8,4,5]]
    }
}