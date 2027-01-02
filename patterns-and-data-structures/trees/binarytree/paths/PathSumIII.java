package patterns.trees.binarytree.paths;

import java.util.HashMap;
import java.util.Map;

public class PathSumIII {
    /*-
     * Problem : Path Sum III
     * LeetCode : #437
     * Link:
     * https://leetcode.com/problems/path-sum-iii/
     * Pattern : DFS + Prefix Sum + HashMap (Backtracking)
     * Difficulty : Medium
     * Date Solved: December 2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Keep the running sum from the root to the current node.
     * Count how many earlier running sums equal
     * currSum - targetSum.
     * - Start the map with {0 : 1}.
     * - Add node.val to currSum.
     * - Add map[currSum - targetSum] to count.
     * - Record currSum, then recurse left and right.
     * - Remove currSum before returning.
     *
     * Why It Works:
     * The sum of a downward path is the current prefix sum
     * minus the prefix sum just above the path. So every
     * earlier prefix equal to currSum - targetSum marks one
     * valid path ending here. {0 : 1} covers paths that
     * start at the root. Removing currSum on the way back
     * stops one branch from using another branch's sums.
     *
     * Dry run for targetSum = 8:
     *
     *            10
     *           /  \
     *          5    -3
     *         / \     \
     *        3   2     11
     *       / \   \
     *      3  -2   1
     *
     * node   currSum   need   found
     * 10     10        2      0
     * 5      15        7      0
     * 3      18        10     1   (5 -> 3)
     * 3      21        13     0
     * -2     16        8      0
     * 2      17        9      0
     * 1      18        10     1   (5 -> 2 -> 1)
     * -3     7         -1     0
     * 11     18        10     1   (-3 -> 11)
     *
     * Result: 3
     *
     * Pattern Insight:
     * This is Subarray Sum Equals K (#560) on a tree.
     * Key idea:
     * - Count of paths or subarrays with sum K means
     *   prefix sum + HashMap.
     * - On a tree, undo the map update after recursion.
     * Compare with Path Sum (#112) and Path Sum II (#113):
     * those paths must go from root to leaf.
     *
     * Mistake I Made:
     * - Used int for currSum. Large values overflow and give
     *   a wrong count, so use long.
     *
     * Time Complexity: O(n) // every node is visited once, average O(1) map work
     * Space Complexity: O(n) // map keys plus recursion stack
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

    // Return the number of downward paths whose sum is targetSum.

    public static int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);

        return count(root, targetSum, 0L, map);
    }

    private static int count(TreeNode node, int targetSum, long currSum, Map<Long, Integer> map) {
        // base case
        if (node == null)
            return 0;

        currSum += node.val;
        int paths = map.getOrDefault(currSum - targetSum, 0); // paths ending here

        map.put(currSum, map.getOrDefault(currSum, 0) + 1); // choose

        paths += count(node.left, targetSum, currSum, map); // left
        paths += count(node.right, targetSum, currSum, map); // right

        map.put(currSum, map.get(currSum) - 1); // undo

        return paths;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(10,
                new TreeNode(5,
                        new TreeNode(3, new TreeNode(3), new TreeNode(-2)),
                        new TreeNode(2, null, new TreeNode(1))),
                new TreeNode(-3, null, new TreeNode(11)));

        System.out.println(pathSum(root, 8));
        // Expected: 3
    }
}